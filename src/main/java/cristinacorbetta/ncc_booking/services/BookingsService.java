package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.components.FareCalculator;
import cristinacorbetta.ncc_booking.entities.*;
import cristinacorbetta.ncc_booking.exceptions.BadRequestException;
import cristinacorbetta.ncc_booking.exceptions.NotFoundException;
import cristinacorbetta.ncc_booking.payloads.NewHourlyBookingDTO;
import cristinacorbetta.ncc_booking.payloads.NewTransferBookingDTO;
import cristinacorbetta.ncc_booking.repositories.BookingsRepository;
import cristinacorbetta.ncc_booking.repositories.ExtrasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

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

    // ---------- Create ----------

    public Booking createTransfer(User client, NewTransferBookingDTO body) {
        Vehicle vehicle = vehiclesService.findById(body.vehicleId());
        checkPassengers(vehicle, body.passengers());
        List<Extra> extras = loadExtras(body.extraIds());

        TransferBooking booking = new TransferBooking(body.pickupDateTime(), body.pickupAddress(),
                body.passengers(), client, vehicle, body.dropoffAddress(), body.distanceKm());
        booking.setExtras(extras);
        booking.setPrice(fareCalculator.calculateTransfer(vehicle, body.distanceKm()) + sumExtras(extras));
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