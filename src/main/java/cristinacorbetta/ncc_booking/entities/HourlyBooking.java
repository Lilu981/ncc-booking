package cristinacorbetta.ncc_booking.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "hourly_bookings")
public class HourlyBooking extends Booking {

    private int hours;

    public HourlyBooking() {
    }

    public HourlyBooking(LocalDateTime pickupDateTime, String pickupAddress, int passengers,
                         User client, Vehicle vehicle, int hours) {
        super(pickupDateTime, pickupAddress, passengers, client, vehicle);
        this.hours = hours;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    @Override
    public String toString() {
        return "HourlyBooking{" +
                "hours=" + hours +
                '}';
    }
}
