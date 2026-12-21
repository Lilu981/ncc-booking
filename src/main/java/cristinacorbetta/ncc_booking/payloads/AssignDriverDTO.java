package cristinacorbetta.ncc_booking.payloads;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AssignDriverDTO(
        @NotNull(message = "Driver id is required")
        UUID driverId
) {
}
