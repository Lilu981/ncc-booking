package cristinacorbetta.ncc_booking.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "transfer_bookings")
public class TransferBooking extends Booking {

    @Column(name = "dropoff_address", nullable = false)
    private String dropoffAddress;

    @Column(name = "distance_km")
    private double distanceKm;

    public TransferBooking() {
    }

    public TransferBooking(LocalDateTime pickupDateTime, String pickupAddress, int passengers,
                           User client, Vehicle vehicle, String dropoffAddress, double distanceKm) {
        super(pickupDateTime, pickupAddress, passengers, client, vehicle);
        this.dropoffAddress = dropoffAddress;
        this.distanceKm = distanceKm;
    }

    public String getDropoffAddress() {
        return dropoffAddress;
    }

    public void setDropoffAddress(String dropoffAddress) {
        this.dropoffAddress = dropoffAddress;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    @Override
    public String toString() {
        return "TransferBooking{" +
                "dropoffAddress='" + dropoffAddress + '\'' +
                ", distanceKm=" + distanceKm +
                '}';
    }
}