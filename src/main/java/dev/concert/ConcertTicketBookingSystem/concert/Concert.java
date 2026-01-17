package dev.concert.ConcertTicketBookingSystem.concert;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

public record Concert(
    @Id
    Integer id,
    String artist,
    String venue,
    LocalDateTime dateTime,
    @Version
    Integer version
) {}