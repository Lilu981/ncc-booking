# 🚘 NCC Booking API

Backend REST API for an **NCC (chauffeur service) company**: clients book transfers or hourly services with a luxury car
and driver, the admin manages the fleet and assigns drivers, and drivers complete their rides.

The domain is based on a real chauffeur company in Romagna (Italy): Mercedes E Class, S Class and V Class vehicles,
per-km and per-hour fares, night supplements, driver meals, tolls and so on.

Final project for the **Back-end Programming** course – EPICODE Institute of Technology.

---

## 🛠️ Tech stack

|                  |                                                                                                  |
|------------------|--------------------------------------------------------------------------------------------------|
| Language         | Java 21                                                                                          |
| Framework        | Spring Boot 4 (Web MVC, Data JPA, Validation, Security)                                          |
| Database         | PostgreSQL                                                                                       |
| Authentication   | JWT (JJWT) + BCrypt                                                                              |
| Third-party APIs | OpenStreetMap **Nominatim** (geocoding), **OSRM** (road distance), **Cloudinary** (image upload) |
| Build tool       | Maven                                                                                            |
| API testing      | Postman                                                                                          |

---

## ✨ Features

- **User management**: registration, login with JWT, profile view/update, profile picture upload on Cloudinary
- **3 roles** with different permissions: `ADMIN`, `DRIVER`, `CLIENT`
- **Fleet and extras management** (admin)
- **Driver profiles** with license number, expiry date and KB certificate (one-to-one with the user)
- **Two kinds of booking** (JPA inheritance, `JOINED` strategy):
    - **Transfer** – from an address to another, charged **per km**: the distance is **calculated automatically** from
      the two addresses using Nominatim + OSRM
    - **Hourly** – car and driver at disposal, charged **per hour**
- **Automatic price calculation** based on the chosen vehicle rates + selected extras
- **Business rules**: passengers cannot exceed vehicle capacity, unique plates/emails/license numbers, expired licenses
  rejected
- **Booking lifecycle**: `PENDING → CONFIRMED → COMPLETED`, or `CANCELLED`
- **Queries**: pagination and sorting, search with multiple conditions (status + date range), vehicles by capacity, *
  *monthly revenue** and **drivers ranking** (JPQL aggregations)
- **Validation and error handling** with structured JSON responses (400, 401, 403, 404, 500)

---

## 👥 Roles and permissions

| Action                                                     | CLIENT | DRIVER | ADMIN |
|------------------------------------------------------------|:------:|:------:|:-----:|
| View / update own profile, upload avatar                   |   ✅    |   ✅    |   ✅   |
| View vehicles and extras                                   |   ✅    |   ✅    |   ✅   |
| Create transfer / hourly bookings                          |   ✅    |        |       |
| View own bookings, cancel own bookings                     |   ✅    |        |       |
| View own driver profile and assigned rides, complete rides |        |   ✅    |       |
| Manage vehicles and extras (create, update, delete)        |        |        |   ✅   |
| Manage users and roles, create driver profiles             |        |        |   ✅   |
| View all bookings, search, assign drivers                  |        |        |   ✅   |
| Statistics                                                 |        |        |   ✅   |

New users always register as `CLIENT`. A default `ADMIN` is created automatically at startup (see environment
variables). The admin can promote a user to `DRIVER`.

---

## 🗂️ Data model (8 tables)

```mermaid
erDiagram
    USERS ||--o| DRIVER_PROFILES : "has (1:1)"
    USERS ||--o{ BOOKINGS : "books as client (1:N)"
    USERS ||--o{ BOOKINGS : "drives (1:N)"
    VEHICLES ||--o{ BOOKINGS : "used in (1:N)"
    BOOKINGS }o--o{ EXTRAS : "booking_extras (N:M)"
    BOOKINGS ||--o| TRANSFER_BOOKINGS : "inheritance"
    BOOKINGS ||--o| HOURLY_BOOKINGS : "inheritance"
```

- `users`, `driver_profiles`, `vehicles`, `extras`, `bookings`, `booking_extras` (join table), `transfer_bookings`,
  `hourly_bookings`
- **Inheritance**: `Booking` (abstract) → `TransferBooking` (drop-off address, km) / `HourlyBooking` (hours), strategy
  `JOINED`

---

## ⚙️ Environment variables

Create a file named **`env.properties`** in the project root (same folder as `pom.xml`). You can copy
`env.properties.example`:

| Variable            | Description                                                 |
|---------------------|-------------------------------------------------------------|
| `PG_PASSWORD`       | Password of the local PostgreSQL user `postgres`            |
| `JWT_SECRET`        | Secret key used to sign JWT tokens (at least 32 characters) |
| `ADMIN_EMAIL`       | Email of the default admin created at startup               |
| `ADMIN_PASSWORD`    | Password of the default admin                               |
| `CLOUDINARY_NAME`   | Cloudinary cloud name                                       |
| `CLOUDINARY_KEY`    | Cloudinary API key                                          |
| `CLOUDINARY_SECRET` | Cloudinary API secret                                       |

> `env.properties` is listed in `.gitignore` and is never committed.
> Nominatim and OSRM are free public services and don't need any key.

---

## ▶️ How to run

**Requirements:** Java 21, Maven, PostgreSQL.

1. Create an empty database called **`ncc_booking`** (e.g. with pgAdmin).
2. Create the `env.properties` file as described above.
3. Start the application:
    - from IntelliJ: run `NccBookingApplication`
    - or from the terminal: `./mvnw spring-boot:run`
4. The API is available at **`http://localhost:3001`**.

Tables are created automatically by Hibernate (`ddl-auto=update`) and the default admin is created at the first start.

---

## 📮 Postman collection

The collection is in **`postman/NCC-Booking.postman_collection.json`** (import it in Postman).

- Requests are organized in folders: **Auth, Users, Drivers, Vehicles, Extras, Fares, Bookings, Stats**.
- Authorization is configured at collection level with **Bearer `{{token}}`**: every **Login** request automatically
  saves the token in the collection variable, so after logging in all the other requests work without copying the token.
- Use **Login as admin / Login as client / Login as driver** to switch role.

**Suggested flow on an empty database:**

1. `Login as admin` → create vehicles and extras
2. `Register` a few users → as admin, `Update user role` to `DRIVER` and `Create driver profile`
3. `Login as client` → `Create transfer booking` / `Create hourly booking`
4. `Login as admin` → `Assign driver`
5. `Login as driver` → `Get my assigned rides` → `Complete booking`
6. `Login as admin` → `Monthly revenue`, `Drivers ranking`

> In the requests that contain an id in the URL (e.g. `/bookings/{id}/assign`), replace it with an id returned by your
> own database.
> For `Upload avatar`, select an image from your computer in Body → form-data → key `avatar`.

---

## 🔗 Endpoints

| Method              | Endpoint                                                              | Role   |
|---------------------|-----------------------------------------------------------------------|--------|
| POST                | `/auth/register`                                                      | public |
| POST                | `/auth/login`                                                         | public |
| GET                 | `/fares/transfer?km=` · `/fares/hourly?hours=`                        | public |
| GET / PUT           | `/users/me`                                                           | any    |
| PATCH               | `/users/me/avatar`                                                    | any    |
| GET                 | `/users` · `/users/{id}`                                              | ADMIN  |
| PATCH               | `/users/{id}/role`                                                    | ADMIN  |
| GET                 | `/drivers`                                                            | ADMIN  |
| POST                | `/drivers/{userId}/profile`                                           | ADMIN  |
| GET                 | `/drivers/me`                                                         | DRIVER |
| GET                 | `/vehicles` · `/vehicles/{id}` · `/vehicles/capacity?passengers=`     | any    |
| POST / PUT / DELETE | `/vehicles` · `/vehicles/{id}`                                        | ADMIN  |
| GET                 | `/extras` · `/extras/{id}`                                            | any    |
| POST / PUT / DELETE | `/extras` · `/extras/{id}`                                            | ADMIN  |
| POST                | `/bookings/transfer` · `/bookings/hourly`                             | CLIENT |
| GET                 | `/bookings/me`                                                        | CLIENT |
| PATCH               | `/bookings/{id}/cancel`                                               | CLIENT |
| GET                 | `/bookings/assigned`                                                  | DRIVER |
| PATCH               | `/bookings/{id}/complete`                                             | DRIVER |
| GET                 | `/bookings` · `/bookings/{id}` · `/bookings/search?status=&from=&to=` | ADMIN  |
| PATCH               | `/bookings/{id}/assign`                                               | ADMIN  |
| GET                 | `/stats/revenue` · `/stats/drivers`                                   | ADMIN  |

---

## 👩‍💻 Author

**Cristina Corbetta** – EPICODE Institute of Technology