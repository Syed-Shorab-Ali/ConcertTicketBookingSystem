package dev.concert.ConcertTicketBookingSystem.booking;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import java.time.LocalDateTime;

public record Booking(
    @Id
    Integer id,
    Integer clientId,
    Integer concertId,
    Integer totalPrice,
    BookingStatus status,
    LocalDateTime createdAt,
    @Version
    Integer version
) {
    public Booking withStatus(BookingStatus newStatus) {
        return new Booking(id, clientId, concertId, totalPrice, newStatus, createdAt, version);
    }
}