package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.entities.Vehicle;
import cristinacorbetta.ncc_booking.payloads.NewVehicleDTO;
import cristinacorbetta.ncc_booking.services.VehiclesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/vehicles")
public class VehiclesController {

    @Autowired
    private VehiclesService vehiclesService;

    // GET /vehicles?page=0&size=10&sortBy=model
    @GetMapping
    public Page<Vehicle> getAll(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(defaultValue = "id") String sortBy) {
        return vehiclesService.findAll(page, size, sortBy);
    }

    // GET /vehicles/{vehicleId}
    @GetMapping("/{vehicleId}")
    public Vehicle getById(@PathVariable UUID vehicleId) {
        return vehiclesService.findById(vehicleId);
    }

    // GET /vehicles/capacity?passengers=5
    @GetMapping("/capacity")
    public List<Vehicle> getByCapacity(@RequestParam int passengers) {
        return vehiclesService.findByCapacity(passengers);
    }

    // POST /vehicles
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAuthority('ADMIN')")
    public Vehicle create(@RequestBody @Validated NewVehicleDTO body) {
        return vehiclesService.save(body);
    }

    // PUT /vehicles/{vehicleId}
    @PutMapping("/{vehicleId}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Vehicle update(@PathVariable UUID vehicleId, @RequestBody @Validated NewVehicleDTO body) {
        return vehiclesService.findByIdAndUpdate(vehicleId, body);
    }

    // DELETE /vehicles/{vehicleId}
    @DeleteMapping("/{vehicleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAuthority('ADMIN')")
    public void delete(@PathVariable UUID vehicleId) {
        vehiclesService.findByIdAndDelete(vehicleId);
    }
}
