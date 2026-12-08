package com.koda.kodaticket.ticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.koda.kodaticket.ticket.entities.Ticket;

public interface TicketRepository {
    List<Ticket> findAfter(long afterId, int limit);
    Optional<Ticket> findById(long id);
    Ticket create(String name, BigDecimal price, int stock);
    boolean insertIfAbsent(Ticket ticket);
    Optional<Ticket> update(Ticket ticket);
    boolean deleteById(long id);
}
