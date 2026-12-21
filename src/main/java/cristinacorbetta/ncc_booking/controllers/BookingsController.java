package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.entities.Booking;
import cristinacorbetta.ncc_booking.entities.BookingStatus;
import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.payloads.AssignDriverDTO;
import cristinacorbetta.ncc_booking.payloads.NewHourlyBookingDTO;
import cristinacorbetta.ncc_booking.payloads.NewTransferBookingDTO;
import cristinacorbetta.ncc_booking.services.BookingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/bookings")
public class BookingsController {

    @Autowired
    private BookingsService bookingsService;

    // ----- CLIENT -----

    // POST /bookings/transfer
    @PostMapping("/transfer")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('CLIENT')")
    public Booking createTransfer(@AuthenticationPrincipal User currentUser,
                                  @RequestBody @Validated NewTransferBookingDTO body) {
        return bookingsService.createTransfer(currentUser, body);
    }

    // POST /bookings/hourly
    @PostMapping("/hourly")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('CLIENT')")
    public Booking createHourly(@AuthenticationPrincipal User currentUser,
                                @RequestBody @Validated NewHourlyBookingDTO body) {
        return bookingsService.createHourly(currentUser, body);
    }

    // GET /bookings/me
    @GetMapping("/me")
    @PreAuthorize("hasAuthority('CLIENT')")
    public Page<Booking> getMyBookings(@AuthenticationPrincipal User currentUser,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return bookingsService.findByClient(currentUser, page, size);
    }

    // ----- DRIVER -----

    // GET /bookings/assigned
    @GetMapping("/assigned")
    @PreAuthorize("hasAuthority('DRIVER')")
    public Page<Booking> getMyAssignedRides(@AuthenticationPrincipal User currentUser,
                                            @RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "10") int size) {
        return bookingsService.findByDriver(currentUser, page, size);
    }

    // ----- ADMIN -----

    // GET /bookings?page=0&size=10&sortBy=pickupDateTime
    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public Page<Booking> getAll(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(defaultValue = "pickupDateTime") String sortBy) {
        return bookingsService.findAll(page, size, sortBy);
    }

    // GET /bookings/{bookingId}
    @GetMapping("/{bookingId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Booking getById(@PathVariable UUID bookingId) {
        return bookingsService.findById(bookingId);
    }

    // GET /bookings/search?status=CONFIRMED&from=2026-12-01&to=2026-12-31
    @GetMapping("/search")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Page<Booking> search(@RequestParam BookingStatus status,
                                @RequestParam LocalDate from,
                                @RequestParam LocalDate to,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        return bookingsService.search(status, from, to, page, size);
    }

    // ----- Lifecycle -----

    // PATCH /bookings/{bookingId}/assign  (ADMIN)
    @PatchMapping("/{bookingId}/assign")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Booking assignDriver(@PathVariable UUID bookingId, @RequestBody @Validated AssignDriverDTO body) {
        return bookingsService.assignDriver(bookingId, body);
    }

    // PATCH /bookings/{bookingId}/complete  (DRIVER)
    @PatchMapping("/{bookingId}/complete")
    @PreAuthorize("hasAuthority('DRIVER')")
    public Booking complete(@PathVariable UUID bookingId, @AuthenticationPrincipal User currentUser) {
        return bookingsService.complete(bookingId, currentUser);
    }

    // PATCH /bookings/{bookingId}/cancel  (CLIENT)
    @PatchMapping("/{bookingId}/cancel")
    @PreAuthorize("hasAuthority('CLIENT')")
    public Booking cancel(@PathVariable UUID bookingId, @AuthenticationPrincipal User currentUser) {
        return bookingsService.cancel(bookingId, currentUser);
    }
}