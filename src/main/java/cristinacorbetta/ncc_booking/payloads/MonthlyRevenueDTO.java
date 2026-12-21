package cristinacorbetta.ncc_booking.payloads;

public record MonthlyRevenueDTO(Integer year, Integer month, Double revenue, Long bookings) {
}