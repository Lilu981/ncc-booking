package cristinacorbetta.ncc_booking.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record NewExtraDTO(
        @NotBlank(message = "Name is required")
        String name,

        @PositiveOrZero(message = "Price cannot be negative")
        double price
) {
}
