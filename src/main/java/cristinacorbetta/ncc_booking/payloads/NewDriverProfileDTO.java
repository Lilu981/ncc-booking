package cristinacorbetta.ncc_booking.payloads;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record NewDriverProfileDTO(
        @NotBlank(message = "License number is required")
        String licenseNumber,

        @NotNull(message = "License expiry date is required")
        @Future(message = "License must not be expired")
        LocalDate licenseExpiry,

        @NotBlank(message = "KB number is required")
        String kbNumber
) {
}
