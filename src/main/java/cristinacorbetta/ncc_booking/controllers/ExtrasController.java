package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.entities.Extra;
import cristinacorbetta.ncc_booking.payloads.NewExtraDTO;
import cristinacorbetta.ncc_booking.services.ExtrasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/extras")
public class ExtrasController {

    @Autowired
    private ExtrasService extrasService;

    @GetMapping
    public List<Extra> getAll() {
        return extrasService.findAll();
    }

    @GetMapping("/{extraId}")
    public Extra getById(@PathVariable UUID extraId) {
        return extrasService.findById(extraId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Extra create(@RequestBody @Validated NewExtraDTO body) {
        return extrasService.save(body);
    }

    @PutMapping("/{extraId}")
    public Extra update(@PathVariable UUID extraId, @RequestBody @Validated NewExtraDTO body) {
        return extrasService.findByIdAndUpdate(extraId, body);
    }

    @DeleteMapping("/{extraId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID extraId) {
        extrasService.findByIdAndDelete(extraId);
    }
}
