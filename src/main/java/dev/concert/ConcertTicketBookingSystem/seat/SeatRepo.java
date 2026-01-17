package dev.concert.ConcertTicketBookingSystem.seat;

import org.springframework.data.repository.ListCrudRepository;
import java.util.List;
import java.util.Optional;

public interface SeatRepo extends ListCrudRepository<Seat, Integer> {
    List<Seat> findByConcertId(Integer concertId);
    List<Seat> findByConcertIdAndStatus(Integer concertId, SeatStatus status);
    List<Seat> findByBookingId(Integer bookingId);
    Optional<Seat> findByConcertIdAndSeatNumber(Integer concertId, String seatNumber);
}