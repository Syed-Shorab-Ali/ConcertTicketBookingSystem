package dev.concert.ConcertTicketBookingSystem.booking;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import dev.concert.ConcertTicketBookingSystem.concert.Concert;
import dev.concert.ConcertTicketBookingSystem.concert.ConcertRepo;
import dev.concert.ConcertTicketBookingSystem.concert.ConcertNotFoundException;
import dev.concert.ConcertTicketBookingSystem.client.Client;
import dev.concert.ConcertTicketBookingSystem.client.ClientNotFoundException;
import dev.concert.ConcertTicketBookingSystem.client.ClientRepo;
import dev.concert.ConcertTicketBookingSystem.seat.Seat;
import dev.concert.ConcertTicketBookingSystem.seat.SeatNotAvailableException;
import dev.concert.ConcertTicketBookingSystem.seat.SeatRepo;
import dev.concert.ConcertTicketBookingSystem.seat.SeatStatus;

@Service
public class BookingService {
    private final ClientRepo clientRepo;
    private final SeatRepo seatRepo;
    private final ConcertRepo concertRepo;
    private final BookingRepo bookingRepo;
    private final Object lock = new Object();

    public BookingService(ClientRepo clientRepo, SeatRepo seatRepo, ConcertRepo concertRepo, BookingRepo bookingRepo) {
        this.clientRepo = clientRepo;
        this.seatRepo = seatRepo;
        this.concertRepo = concertRepo;
        this.bookingRepo = bookingRepo;
    }

    @Transactional
    public Booking createBooking(Integer clientId, Integer concertId, List<String> seatNumbers) {
        synchronized (lock) {
            // Validate client
            Client client = clientRepo.findById(clientId)
                .orElseThrow(() -> new ClientNotFoundException());
            
            // Validate concert
            Concert concert = concertRepo.findById(concertId)
                .orElseThrow(() -> new ConcertNotFoundException());
            
            // Get and validate seats
            List<Seat> seats = seatNumbers.stream()
                .map(seatNumber -> seatRepo.findByConcertIdAndSeatNumber(concertId, seatNumber)
                    .orElseThrow(() -> new SeatNotAvailableException("Seat" + seatNumber + "not found")))
                .toList();
            
            // Check seat availability
            for (Seat seat : seats) {
                if (seat.status() != SeatStatus.AVAILABLE) {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, 
                        "Seat " + seat.seatNumber() + " is not available");
                }
            }
            
            // Calculate total price
            int totalPrice = seats.stream()
                .mapToInt(Seat::price)
                .sum();
            
            // Create booking
            Booking booking = new Booking(
                null,
                clientId,
                concertId,
                totalPrice,
                BookingStatus.PENDING,
                LocalDateTime.now(),
                null
            );
            
            Booking savedBooking = this.bookingRepo.save(booking);
            
            // Update seats status
            List<Seat> updatedSeats = seats.stream()
                .map(seat -> seat.withStatus(SeatStatus.BOOKED, savedBooking.id()))
                .toList();
            
            this.seatRepo.saveAll(updatedSeats);
            
            // Update booking status to CONFIRMED
            Booking confirmedBooking = savedBooking.withStatus(BookingStatus.CONFIRMED);
            this.bookingRepo.save(confirmedBooking);
            
            return confirmedBooking;
        }
    }

    @Transactional
    public void cancelBooking(Integer bookingId) {
        synchronized (lock) {
            Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found"));
            
            if (booking.status() != BookingStatus.CONFIRMED) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, 
                    "Only confirmed bookings can be cancelled");
            }
            
            // Get all seats for this booking
            List<Seat> bookedSeats = seatRepo.findByBookingId(bookingId);
            
            // Release seats
            List<Seat> updatedSeats = bookedSeats.stream()
                .map(seat -> seat.withStatus(SeatStatus.AVAILABLE, null))
                .toList();
            
            seatRepo.saveAll(updatedSeats);
            
            // Update booking status
            Booking cancelledBooking = booking.withStatus(BookingStatus.CANCELLED);
            bookingRepo.save(cancelledBooking);
            
        }
    }

    public List<Booking> getClientBookings(Integer clientId) {
        return bookingRepo.findByClientId(clientId);
    }

    public List<Booking> getConcertBookings(Integer concertId) {
        return bookingRepo.findByConcertId(concertId);
    }

}