package cristinacorbetta.ncc_booking.payloads;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NominatimResultDTO(String lat, String lon) {
}
