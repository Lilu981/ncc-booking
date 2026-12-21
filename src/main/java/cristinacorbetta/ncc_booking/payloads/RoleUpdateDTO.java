package cristinacorbetta.ncc_booking.payloads;

import cristinacorbetta.ncc_booking.entities.Role;
import jakarta.validation.constraints.NotNull;

public record RoleUpdateDTO(
        @NotNull(message = "Role is required")
        Role role
) {
}