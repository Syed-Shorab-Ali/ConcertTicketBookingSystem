package dev.concert.ConcertTicketBookingSystem.concert;

import org.springframework.data.repository.ListCrudRepository;

public interface ConcertRepo extends ListCrudRepository<Concert, Integer> {}