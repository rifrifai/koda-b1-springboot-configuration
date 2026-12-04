package com.koda.kodaticket.services;

import java.util.List;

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
}
