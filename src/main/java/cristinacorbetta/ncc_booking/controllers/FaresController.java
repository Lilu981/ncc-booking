package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.components.FareCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fares")
public class FaresController {

    @Autowired
    private FareCalculator fareCalculator;

    // GET http://localhost:3001/fares/transfer?km=30
    @GetMapping("/transfer")
    public double getTransferFare(@RequestParam double km) {
        return fareCalculator.calculateTransfer(km);
    }

    // GET http://localhost:3001/fares/hourly?hours=3
    @GetMapping("/hourly")
    public double getHourlyFare(@RequestParam double hours) {
        return fareCalculator.calculateHourly(hours);
    }
}