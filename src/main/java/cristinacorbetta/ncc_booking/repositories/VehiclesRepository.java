package cristinacorbetta.ncc_booking.repositories;

import cristinacorbetta.ncc_booking.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VehiclesRepository extends JpaRepository<Vehicle, UUID> {
    boolean existsByPlate(String plate);

    List<Vehicle> findByMaxPassengersGreaterThanEqualOrderByPricePerKmAsc(int passengers);
}