package cristinacorbetta.ncc_booking.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "driver_profiles")
public class DriverProfile {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "license_number", nullable = false, unique = true)
    private String licenseNumber;

    @Column(name = "license_expiry")
    private LocalDate licenseExpiry;

    @Column(name = "kb_number")
    private String kbNumber;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    public DriverProfile() {
    }

    public DriverProfile(String licenseNumber, LocalDate licenseExpiry, String kbNumber, User user) {
        this.licenseNumber = licenseNumber;
        this.licenseExpiry = licenseExpiry;
        this.kbNumber = kbNumber;
        this.user = user;
    }

    public UUID getId() {
        return id;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public LocalDate getLicenseExpiry() {
        return licenseExpiry;
    }

    public void setLicenseExpiry(LocalDate licenseExpiry) {
        this.licenseExpiry = licenseExpiry;
    }

    public String getKbNumber() {
        return kbNumber;
    }

    public void setKbNumber(String kbNumber) {
        this.kbNumber = kbNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "DriverProfile{" +
                "id=" + id +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", licenseExpiry=" + licenseExpiry +
                ", kbNumber='" + kbNumber + '\'' +
                ", user=" + user +
                '}';
    }
}