package cristinacorbetta.ncc_booking.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "bookings")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Booking {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "pickup_date_time", nullable = false)
    private LocalDateTime pickupDateTime;

    @Column(name = "pickup_address", nullable = false)
    private String pickupAddress;

    private int passengers;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private double price;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private User driver;

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @ManyToMany
    @JoinTable(name = "booking_extras",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "extra_id"))
    private List<Extra> extras = new ArrayList<>();

    public Booking() {
    }

    public Booking(LocalDateTime pickupDateTime, String pickupAddress, int passengers,
                   User client, Vehicle vehicle) {
        this.pickupDateTime = pickupDateTime;
        this.pickupAddress = pickupAddress;
        this.passengers = passengers;
        this.client = client;
        this.vehicle = vehicle;
        this.status = BookingStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getPickupDateTime() {
        return pickupDateTime;
    }

    public void setPickupDateTime(LocalDateTime pickupDateTime) {
        this.pickupDateTime = pickupDateTime;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public User getClient() {
        return client;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public User getDriver() {
        return driver;
    }

    public void setDriver(User driver) {
        this.driver = driver;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public List<Extra> getExtras() {
        return extras;
    }

    public void setExtras(List<Extra> extras) {
        this.extras = extras;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", pickupDateTime=" + pickupDateTime +
                ", pickupAddress='" + pickupAddress + '\'' +
                ", passengers=" + passengers +
                ", status=" + status +
                ", price=" + price +
                ", createdAt=" + createdAt +
                ", client=" + client +
                ", driver=" + driver +
                ", vehicle=" + vehicle +
                ", extras=" + extras +
                '}';
    }
}
