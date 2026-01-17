package dev.concert.ConcertTicketBookingSystem.client;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

import jakarta.validation.constraints.NotEmpty;

public record Client(
    @Id
    Integer id,
    @NotEmpty
    String name,
    @NotEmpty
    String email,
    @Version
    Integer version
) {}