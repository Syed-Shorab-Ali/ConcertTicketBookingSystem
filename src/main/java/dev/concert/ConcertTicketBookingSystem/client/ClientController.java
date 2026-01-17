package dev.concert.ConcertTicketBookingSystem.client;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/users") 
public class ClientController {

    private final ClientRepo userRepo;

    public ClientController(ClientRepo userRepo) {
        this.userRepo = userRepo;
    }

    @GetMapping("") 
    public List<Client> findall() {
        return this.userRepo.findAll(); 
    }

    @GetMapping("/{id}") 
    public Client finById(@PathVariable int id) {

        Optional<Client> user = this.userRepo.findById(id);

        if (user.isEmpty()) {
            throw new ClientNotFoundException();
        }
        return user.get();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("")
    public void create(@Valid @RequestBody Client user) {
        this.userRepo.save(user);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        this.userRepo.deleteById(id);
    }

}
