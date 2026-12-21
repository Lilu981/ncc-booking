package cristinacorbetta.ncc_booking.services;

import cristinacorbetta.ncc_booking.exceptions.BadRequestException;
import cristinacorbetta.ncc_booking.payloads.NominatimResultDTO;
import cristinacorbetta.ncc_booking.payloads.OsrmResponseDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class DistanceService {

    private final RestClient restClient = RestClient.builder()
            .defaultHeader("User-Agent", "ncc-booking-student-project")
            .defaultHeader("Accept-Encoding", "identity")
            .build();

    // Returns the driving distance in km between two addresses
    public double calculateKm(String fromAddress, String toAddress) {
        NominatimResultDTO from = geocode(fromAddress);
        NominatimResultDTO to = geocode(toAddress);

        OsrmResponseDTO response = restClient.get()
                .uri("https://router.project-osrm.org/route/v1/driving/{fromLon},{fromLat};{toLon},{toLat}?overview=false",
                        from.lon(), from.lat(), to.lon(), to.lat())
                .retrieve()
                .body(OsrmResponseDTO.class);

        if (response == null || response.routes() == null || response.routes().isEmpty()) {
            throw new BadRequestException("No route found between the two addresses");
        }
        double meters = response.routes().get(0).distance();
        return Math.round(meters / 100.0) / 10.0; // km with 1 decimal
    }

    // Address -> coordinates (Nominatim / OpenStreetMap)
    private NominatimResultDTO geocode(String address) {
        List<NominatimResultDTO> results = restClient.get()
                .uri("https://nominatim.openstreetmap.org/search?q={address}&format=json&limit=1", address)
                .retrieve()
                .body(new ParameterizedTypeReference<List<NominatimResultDTO>>() {
                });

        if (results == null || results.isEmpty()) {
            throw new BadRequestException("Address not found: " + address);
        }
        return results.get(0);
    }
}
