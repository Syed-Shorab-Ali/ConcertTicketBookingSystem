package dev.concert.ConcertTicketBookingSystem.concert;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import dev.concert.ConcertTicketBookingSystem.seat.Seat;
import dev.concert.ConcertTicketBookingSystem.seat.SeatRepo;
import dev.concert.ConcertTicketBookingSystem.seat.SeatStatus;

@Service
public class ConcertService {
    private final ConcertRepo concertRepo;
    private final SeatRepo seatRepo;

    public ConcertService(ConcertRepo concertRepo, SeatRepo seatRepo) {
        this.concertRepo = concertRepo;
        this.seatRepo = seatRepo;
    }

    public List<Seat> getAvailableSeats(Integer concertId) {
        return seatRepo.findByConcertIdAndStatus(concertId, SeatStatus.AVAILABLE);
    }

    public List<Concert> searchConcerts(String artist, String venue, LocalDateTime dateTime) {
        List<Concert> allConcerts = concertRepo.findAll();
        
        return allConcerts.stream()
            .filter(concert -> 
                (artist == null || concert.artist().equalsIgnoreCase(artist)) &&
                (venue == null || concert.venue().equalsIgnoreCase(venue)) &&
                (dateTime == null || concert.dateTime().equals(dateTime))
            )
            .toList();
    }
}