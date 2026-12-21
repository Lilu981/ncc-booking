package cristinacorbetta.ncc_booking.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private String plate;

    private String brand;
    private String model;

    @Enumerated(EnumType.STRING)
    private VehicleCategory category;

    @Column(name = "max_passengers")
    private int maxPassengers;

    @Column(name = "price_per_km")
    private double pricePerKm;

    @Column(name = "price_per_hour")
    private double pricePerHour;

    public Vehicle() {
    }

    public Vehicle(String plate, String brand, String model, VehicleCategory category,
                   int maxPassengers, double pricePerKm, double pricePerHour) {
        this.plate = plate;
        this.brand = brand;
        this.model = model;
        this.category = category;
        this.maxPassengers = maxPassengers;
        this.pricePerKm = pricePerKm;
        this.pricePerHour = pricePerHour;
    }

    public UUID getId() {
        return id;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public VehicleCategory getCategory() {
        return category;
    }

    public void setCategory(VehicleCategory category) {
        this.category = category;
    }

    public int getMaxPassengers() {
        return maxPassengers;
    }

    public void setMaxPassengers(int maxPassengers) {
        this.maxPassengers = maxPassengers;
    }

    public double getPricePerKm() {
        return pricePerKm;
    }

    public void setPricePerKm(double pricePerKm) {
        this.pricePerKm = pricePerKm;
    }

    public double getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(double pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", plate='" + plate + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", category=" + category +
                ", maxPassengers=" + maxPassengers +
                ", pricePerKm=" + pricePerKm +
                ", pricePerHour=" + pricePerHour +
                '}';
    }
}