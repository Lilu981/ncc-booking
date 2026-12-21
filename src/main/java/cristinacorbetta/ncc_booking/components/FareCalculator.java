package cristinacorbetta.ncc_booking.components;

import cristinacorbetta.ncc_booking.entities.Vehicle;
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

    // Price based on the rates of the chosen vehicle
    public double calculateTransfer(Vehicle vehicle, double km) {
        return Math.round(km * vehicle.getPricePerKm() * 100.0) / 100.0;
    }

    public double calculateHourly(Vehicle vehicle, int hours) {
        return Math.round(hours * vehicle.getPricePerHour() * 100.0) / 100.0;
    }
}