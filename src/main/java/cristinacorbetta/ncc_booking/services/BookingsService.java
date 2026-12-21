package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.components.FareCalculator;
import cristinacorbetta.ncc_booking.entities.*;
import cristinacorbetta.ncc_booking.exceptions.BadRequestException;
import cristinacorbetta.ncc_booking.exceptions.ForbiddenException;
import cristinacorbetta.ncc_booking.exceptions.NotFoundException;
import cristinacorbetta.ncc_booking.payloads.*;
import cristinacorbetta.ncc_booking.repositories.BookingsRepository;
import cristinacorbetta.ncc_booking.repositories.ExtrasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BookingsService {

    @Autowired
    private BookingsRepository bookingsRepository;

    @Autowired
    private ExtrasRepository extrasRepository;

    @Autowired
    private VehiclesService vehiclesService;

    @Autowired
    private FareCalculator fareCalculator;

    @Autowired
    private UsersService usersService;

    @Autowired
    private DistanceService distanceService;

    // ---------- Create ----------

    public Booking createTransfer(User client, NewTransferBookingDTO body) {
        Vehicle vehicle = vehiclesService.findById(body.vehicleId());
        checkPassengers(vehicle, body.passengers());
        List<Extra> extras = loadExtras(body.extraIds());

        double distanceKm = distanceService.calculateKm(body.pickupAddress(), body.dropoffAddress());

        TransferBooking booking = new TransferBooking(body.pickupDateTime(), body.pickupAddress(),
                body.passengers(), client, vehicle, body.dropoffAddress(), distanceKm);
        booking.setExtras(extras);
        booking.setPrice(fareCalculator.calculateTransfer(vehicle, distanceKm) + sumExtras(extras));
        return bookingsRepository.save(booking);
    }

    public Booking createHourly(User client, NewHourlyBookingDTO body) {
        Vehicle vehicle = vehiclesService.findById(body.vehicleId());
        checkPassengers(vehicle, body.passengers());
        List<Extra> extras = loadExtras(body.extraIds());

        HourlyBooking booking = new HourlyBooking(body.pickupDateTime(), body.pickupAddress(),
                body.passengers(), client, vehicle, body.hours());
        booking.setExtras(extras);
        booking.setPrice(fareCalculator.calculateHourly(vehicle, body.hours()) + sumExtras(extras));
        return bookingsRepository.save(booking);
    }

    // ---------- Read ----------

    public Page<Booking> findAll(int page, int size, String sortBy) {
        if (size > 50) size = 50;
        return bookingsRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    public Page<Booking> findByClient(User client, int page, int size) {
        Pageable pageable = PageRequest.of(page, Math.min(size, 50), Sort.by("pickupDateTime"));
        return bookingsRepository.findByClient(client, pageable);
    }

    public Page<Booking> findByDriver(User driver, int page, int size) {
        Pageable pageable = PageRequest.of(page, Math.min(size, 50), Sort.by("pickupDateTime"));
        return bookingsRepository.findByDriver(driver, pageable);
    }

    public Booking findById(UUID id) {
        return bookingsRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    // ---------- Lifecycle ----------

    public Booking assignDriver(UUID bookingId, AssignDriverDTO body) {
        Booking booking = findById(bookingId);
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new BadRequestException("Only pending bookings can be assigned");
        }
        User driver = usersService.findById(body.driverId());
        if (driver.getRole() != Role.DRIVER) {
            throw new BadRequestException("User " + body.driverId() + " is not a driver");
        }
        booking.setDriver(driver);
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingsRepository.save(booking);
    }

    public Booking complete(UUID bookingId, User currentDriver) {
        Booking booking = findById(bookingId);
        if (booking.getDriver() == null || !booking.getDriver().getId().equals(currentDriver.getId())) {
            throw new ForbiddenException("This ride is not assigned to you");
        }
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new BadRequestException("Only confirmed bookings can be completed");
        }
        booking.setStatus(BookingStatus.COMPLETED);
        return bookingsRepository.save(booking);
    }

    public Booking cancel(UUID bookingId, User currentClient) {
        Booking booking = findById(bookingId);
        if (!booking.getClient().getId().equals(currentClient.getId())) {
            throw new ForbiddenException("You can only cancel your own bookings");
        }
        if (booking.getStatus() == BookingStatus.COMPLETED || booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BadRequestException("This booking can no longer be cancelled");
        }
        booking.setStatus(BookingStatus.CANCELLED);
        return bookingsRepository.save(booking);
    }

    // ---------- Queries ----------

    public Page<Booking> search(BookingStatus status, LocalDate from, LocalDate to, int page, int size) {
        Pageable pageable = PageRequest.of(page, Math.min(size, 50), Sort.by("pickupDateTime"));
        return bookingsRepository.findByStatusAndPickupDateTimeBetween(
                status, from.atStartOfDay(), to.plusDays(1).atStartOfDay(), pageable);
    }

    public List<MonthlyRevenueDTO> getMonthlyRevenue() {
        return bookingsRepository.getMonthlyRevenue(BookingStatus.COMPLETED);
    }

    public List<DriverStatsDTO> getDriverStats() {
        return bookingsRepository.getDriverStats(BookingStatus.COMPLETED);
    }

    // ---------- Business rules ----------

    private void checkPassengers(Vehicle vehicle, int passengers) {
        if (passengers > vehicle.getMaxPassengers()) {
            throw new BadRequestException("The " + vehicle.getModel() + " can carry at most "
                    + vehicle.getMaxPassengers() + " passengers");
        }
    }

    private List<Extra> loadExtras(List<UUID> extraIds) {
        List<Extra> extras = new ArrayList<>();
        if (extraIds == null) return extras;
        for (UUID extraId : extraIds) {
            extras.add(extrasRepository.findById(extraId).orElseThrow(() -> new NotFoundException(extraId)));
        }
        return extras;
    }

    private double sumExtras(List<Extra> extras) {
        double total = 0;
        for (Extra extra : extras) {
            total += extra.getPrice();
        }
        return total;
    }
}