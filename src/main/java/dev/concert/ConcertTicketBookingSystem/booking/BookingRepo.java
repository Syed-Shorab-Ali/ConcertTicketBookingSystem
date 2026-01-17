package dev.concert.ConcertTicketBookingSystem.booking;

import org.springframework.data.repository.ListCrudRepository;
import java.util.List;

public interface BookingRepo extends ListCrudRepository<Booking, Integer> {
    List<Booking> findByClientId(Integer clientId);
    List<Booking> findByConcertId(Integer concertId);
}