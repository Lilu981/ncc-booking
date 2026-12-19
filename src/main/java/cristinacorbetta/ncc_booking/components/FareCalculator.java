package cristinacorbetta.ncc_booking.components;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FareCalculator {

    private final double pricePerKm;
    private final double pricePerHour;

    public FareCalculator(@Value("${ncc.fare.per-km}") double pricePerKm,
                          @Value("${ncc.fare.per-hour}") double pricePerHour) {
        this.pricePerKm = pricePerKm;
        this.pricePerHour = pricePerHour;
    }

    // Transfer: point-to-point ride, charged per km
    public double calculateTransfer(double km) {
        return km * pricePerKm;
    }

    // Hourly service: car and driver at disposal, charged per hour
    public double calculateHourly(double hours) {
        return hours * pricePerHour;
    }
}