package com.koda.kodaticket.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.koda.kodaticket.entities.Ticket;

@Repository
public interface TicketRepository {
    List<Ticket> findAll();
    Optional<Ticket> findById(long id);
    boolean insertIfAbsent(Ticket ticket);
}
