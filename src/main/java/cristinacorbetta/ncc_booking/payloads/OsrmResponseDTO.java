package cristinacorbetta.ncc_booking.payloads;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OsrmResponseDTO(List<OsrmRouteDTO> routes) {
}
