package cristinacorbetta.ncc_booking.repositories;

import cristinacorbetta.ncc_booking.entities.Extra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ExtrasRepository extends JpaRepository<Extra, UUID> {
    boolean existsByName(String name);
}