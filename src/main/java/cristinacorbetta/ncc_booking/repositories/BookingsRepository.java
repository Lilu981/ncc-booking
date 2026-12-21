package cristinacorbetta.ncc_booking.repositories;

import cristinacorbetta.ncc_booking.entities.Booking;
import cristinacorbetta.ncc_booking.entities.BookingStatus;
import cristinacorbetta.ncc_booking.entities.User;
import cristinacorbetta.ncc_booking.payloads.DriverStatsDTO;
import cristinacorbetta.ncc_booking.payloads.MonthlyRevenueDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookingsRepository extends JpaRepository<Booking, UUID> {
    Page<Booking> findByClient(User client, Pageable pageable);

    Page<Booking> findByDriver(User driver, Pageable pageable);

    // Multiple conditions: status AND date range
    Page<Booking> findByStatusAndPickupDateTimeBetween(BookingStatus status, LocalDateTime from,
                                                       LocalDateTime to, Pageable pageable);

    // Aggregation: monthly revenue
    @Query("SELECT new cristinacorbetta.ncc_booking.payloads.MonthlyRevenueDTO(" +
            "YEAR(b.pickupDateTime), MONTH(b.pickupDateTime), SUM(b.price), COUNT(b)) " +
            "FROM Booking b WHERE b.status = :status " +
            "GROUP BY YEAR(b.pickupDateTime), MONTH(b.pickupDateTime) " +
            "ORDER BY YEAR(b.pickupDateTime), MONTH(b.pickupDateTime)")
    List<MonthlyRevenueDTO> getMonthlyRevenue(@Param("status") BookingStatus status);

    // Aggregation with JOIN: drivers ranking
    @Query("SELECT new cristinacorbetta.ncc_booking.payloads.DriverStatsDTO(" +
            "d.name, d.surname, COUNT(b), SUM(b.price)) " +
            "FROM Booking b JOIN b.driver d WHERE b.status = :status " +
            "GROUP BY d.id, d.name, d.surname " +
            "ORDER BY COUNT(b) DESC")
    List<DriverStatsDTO> getDriverStats(@Param("status") BookingStatus status);
}
