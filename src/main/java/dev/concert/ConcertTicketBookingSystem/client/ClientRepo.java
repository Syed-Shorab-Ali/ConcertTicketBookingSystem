package dev.concert.ConcertTicketBookingSystem.client;

import org.springframework.data.repository.ListCrudRepository;

public interface ClientRepo extends ListCrudRepository<Client, Integer> {}