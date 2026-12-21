package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.entities.DriverProfile;
import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.payloads.NewDriverProfileDTO;
import cristinacorbetta.ncc_booking.services.DriverProfilesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/drivers")
public class DriversController {

    @Autowired
    private DriverProfilesService driverProfilesService;

    // GET /drivers
    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<DriverProfile> getAll() {
        return driverProfilesService.findAll();
    }

    // POST /drivers/{userId}/profile
    @PostMapping("/{userId}/profile")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('ADMIN')")
    public DriverProfile create(@PathVariable UUID userId, @RequestBody @Validated NewDriverProfileDTO body) {
        return driverProfilesService.create(userId, body);
    }

    // GET /drivers/me
    @GetMapping("/me")
    @PreAuthorize("hasAuthority('DRIVER')")
    public DriverProfile getMyProfile(@AuthenticationPrincipal User currentUser) {
        return driverProfilesService.findByUser(currentUser);
    }
}