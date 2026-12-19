package cristinacorbetta.ncc_booking.payloads;

import cristinacorbetta.ncc_booking.entities.VehicleCategory;
import jakarta.validation.constraints.*;

public record NewVehicleDTO(
        @NotBlank(message = "Plate is required")
        String plate,

        @NotBlank(message = "Brand is required")
        String brand,

        @NotBlank(message = "Model is required")
        String model,

        @NotNull(message = "Category is required")
        VehicleCategory category,

        @Min(value = 1, message = "Max passengers must be at least 1")
        @Max(value = 8, message = "Max passengers cannot exceed 8")
        int maxPassengers,

        @Positive(message = "Price per km must be greater than 0")
        double pricePerKm,

        @Positive(message = "Price per hour must be greater than 0")
        double pricePerHour
) {
}
