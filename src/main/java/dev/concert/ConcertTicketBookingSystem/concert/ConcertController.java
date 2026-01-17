package dev.concert.ConcertTicketBookingSystem.concert;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import java.util.Optional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.concert.ConcertTicketBookingSystem.seat.Seat;

@RestController
@RequestMapping("/api/concerts")
public class ConcertController {
    private final ConcertRepo concertRepo;
    private final ConcertService concertService;

    public ConcertController(ConcertRepo concertRepo, ConcertService concertService) {
        this.concertRepo = concertRepo;
        this.concertService = concertService;
    }

    @GetMapping("")
    public List<Concert> getAllConcerts() {
        return concertRepo.findAll();
    }

    @GetMapping("/{id}")
    public Concert getConcertById(@PathVariable Integer id) {
        
        Optional<Concert> concert = this.concertRepo.findById(id);

        if (concert.isEmpty()) {
            throw new ConcertNotFoundException();
        }

        return concert.get();

    }

    @GetMapping("/{id}/available-seats")
    public List<Seat> getAvailableSeats(@PathVariable Integer id) {
        return this.concertService.getAvailableSeats(id);
    }

    @GetMapping("/search")
    public List<Concert> searchConcerts(
            @RequestParam(required = false) String artist,
            @RequestParam(required = false) String venue,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTime) {
        
        return this.concertService.searchConcerts(artist, venue, dateTime);
    }
}