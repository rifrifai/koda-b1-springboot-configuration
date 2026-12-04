package com.koda.kodaticket.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.entities.Ticket;
import com.koda.kodaticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository repo;

    public List<Ticket> findAll() {
        return repo.findAll();
    }

    public Optional<Ticket> findById(long id){
        if (id <= 0)
            throw new IllegalArgumentException("ID must be greater than 0");

        return repo.findById(id);
    }

    public Ticket create(Ticket ticket) {
        if (ticket.id() <= 0)
            throw new IllegalArgumentException("Ticket ID must be greater than 0");

        boolean isInserted = repo.insertIfAbsent(ticket);
        if (!isInserted)
            throw new IllegalArgumentException("Ticket with ID" + ticket.id() + " has already exist");

        return ticket;
    }
}
