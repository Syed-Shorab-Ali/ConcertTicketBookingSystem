package dev.concert.ConcertTicketBookingSystem.seat;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/seats")
public class SeatController {
    private final SeatRepo seatRepo;

    public SeatController(SeatRepo seatRepo) {
        this.seatRepo = seatRepo;
    }

    @GetMapping("/concert/{concertId}")
    public List<Seat> getSeatsByConcert(@PathVariable Integer concertId) {
        return this.seatRepo.findByConcertId(concertId);
    }

    @GetMapping("/booking/{bookingId}")
    public List<Seat> getSeatsByBookingId(@PathVariable Integer bookingId) {
        return this.seatRepo.findByBookingId(bookingId);    
    }
}