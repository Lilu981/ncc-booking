package cristinacorbetta.ncc_booking.payloads;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record NewTransferBookingDTO(
        @NotNull(message = "Pickup date and time are required")
        @Future(message = "Pickup must be in the future")
        LocalDateTime pickupDateTime,

        @NotBlank(message = "Pickup address is required")
        String pickupAddress,

        @NotBlank(message = "Drop-off address is required")
        String dropoffAddress,

        @Positive(message = "Distance must be greater than 0")
        double distanceKm,

        @Min(value = 1, message = "At least 1 passenger")
        int passengers,

        @NotNull(message = "Vehicle is required")
        UUID vehicleId,

        List<UUID> extraIds
) {
}