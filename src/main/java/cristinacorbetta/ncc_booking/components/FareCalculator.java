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

    // Transfer: da un indirizzo a un altro, si paga a km
    public double calculateTransfer(double km) {
        return km * pricePerKm;
    }

    // Servizio a disposizione: si paga a ore
    public double calculateHourly(double hours) {
        return hours * pricePerHour;
    }
}