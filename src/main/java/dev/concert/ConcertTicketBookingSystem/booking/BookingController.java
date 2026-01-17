package dev.concert.ConcertTicketBookingSystem.booking;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("")
    @ResponseStatus(HttpStatus.CREATED)
    public Booking createBooking(@RequestBody Map<String, Object> request) {
        Integer clientId = (Integer) request.get("clientId");
        Integer concertId = (Integer) request.get("concertId");
        @SuppressWarnings("unchecked")
        List<String> seatNumbers = (List<String>) request.get("seatNumbers");
        
        return this.bookingService.createBooking(clientId, concertId, seatNumbers);
    }

    @DeleteMapping("/{bookingId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelBooking(@PathVariable Integer bookingId) {
        this.bookingService.cancelBooking(bookingId);
    }

    @GetMapping("/client/{clientId}")
    public List<Booking> getClientBookings(@PathVariable Integer clientId) {
        return this.bookingService.getClientBookings(clientId);
    }

    @GetMapping("/concert/{concertId}")
    public List<Booking> getConcertBookings(@PathVariable Integer concertId) {
        return this.bookingService.getConcertBookings(concertId);
    }

}