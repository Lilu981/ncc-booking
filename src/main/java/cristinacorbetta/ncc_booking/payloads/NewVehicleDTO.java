package cristinacorbetta.ncc_booking.payloads;

import cristinacorbetta.ncc_booking.entities.VehicleCategory;
import jakarta.validation.constraints.*;

public record NewVehicleDTO(
        @NotBlank(message = "La targa è obbligatoria")
        String plate,

        @NotBlank(message = "La marca è obbligatoria")
        String brand,

        @NotBlank(message = "Il modello è obbligatorio")
        String model,

        @NotNull(message = "La categoria è obbligatoria")
        VehicleCategory category,

        @Min(value = 1, message = "Il veicolo deve avere almeno 1 posto")
        @Max(value = 8, message = "Massimo 8 passeggeri")
        int maxPassengers,

        @Positive(message = "La tariffa al km deve essere positiva")
        double pricePerKm,

        @Positive(message = "La tariffa oraria deve essere positiva")
        double pricePerHour
) {
}
