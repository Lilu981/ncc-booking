package cristinacorbetta.ncc_booking.repositories;

import cristinacorbetta.ncc_booking.entities.Booking;
import cristinacorbetta.ncc_booking.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BookingsRepository extends JpaRepository<Booking, UUID> {
    Page<Booking> findByClient(User client, Pageable pageable);
    Page<Booking> findByDriver(User driver, Pageable pageable);
}
