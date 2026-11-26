package cristinacorbetta.ncc_booking.components;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class FareDemoRunner implements CommandLineRunner {

    private final FareCalculator fareCalculator;

    public FareDemoRunner(FareCalculator fareCalculator) {
        this.fareCalculator = fareCalculator;
    }

    @Override
    public void run(String... args) {
        System.out.println("Transfer 30 km: " + fareCalculator.calculateTransfer(30) + " €");
        System.out.println("Disposizione 3 ore: " + fareCalculator.calculateHourly(3) + " €");
    }
}