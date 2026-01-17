package dev.concert.ConcertTicketBookingSystem.seat;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

public record Seat(
    @Id
    Integer id,
    Integer concertId,
    Integer bookingId,
    String seatNumber,
    SeatType seatType,
    Integer price,
    SeatStatus status,
    @Version
    Integer version
) {
    public Seat withStatus(SeatStatus newStatus, Integer bookingId) {
        return new Seat(id, concertId, bookingId, seatNumber, seatType, price, newStatus, version);
    }
}