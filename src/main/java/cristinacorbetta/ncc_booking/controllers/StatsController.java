package cristinacorbetta.ncc_booking.controllers;

import cristinacorbetta.ncc_booking.payloads.DriverStatsDTO;
import cristinacorbetta.ncc_booking.payloads.MonthlyRevenueDTO;
import cristinacorbetta.ncc_booking.services.BookingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stats")
@PreAuthorize("hasAuthority('ADMIN')")
public class StatsController {

    @Autowired
    private BookingsService bookingsService;

    // GET /stats/revenue
    @GetMapping("/revenue")
    public List<MonthlyRevenueDTO> getMonthlyRevenue() {
        return bookingsService.getMonthlyRevenue();
    }

    // GET /stats/drivers
    @GetMapping("/drivers")
    public List<DriverStatsDTO> getDriverStats() {
        return bookingsService.getDriverStats();
    }
}
