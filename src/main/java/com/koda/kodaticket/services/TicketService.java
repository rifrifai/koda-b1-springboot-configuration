package com.koda.kodaticket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.Exceptions.TicketRuleViolationException;
import com.koda.kodaticket.entities.Ticket;
import com.koda.kodaticket.entities.TicketPage;
import com.koda.kodaticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository repo;
    private static final int MAX_PAGE_SIZE = 50;
    private static final BigDecimal MIN_TICKET_PRICE = new BigDecimal("1000");

    public Optional<Ticket> findById(long id){
    if (id <= 0)
        throw new IllegalArgumentException("ID must be greater than 0");

        return repo.findById(id);
    }

    public TicketPage findPage(long afterId, int size) {
        if (afterId < 0) throw new IllegalArgumentException("cannot be negative");
        if (size < 1 || size > MAX_PAGE_SIZE)
            throw new IllegalArgumentException("Page size must be between 1 - 100");

        List<Ticket> results = repo.findAfter(afterId, size + 1);
        boolean hasMore = results.size() > size;
        List<Ticket> items = hasMore ? results.subList(0, size) : results;
        Long nextCursor = hasMore ? items.getLast().id() : null;

        return new TicketPage(items, nextCursor);
    }

    public Ticket create(String name, BigDecimal price, int stock) {
        validatePrice(price);
        String normalizedName = normalizeName(name);
        return repo.create(normalizedName, price, stock);
    }

    public Optional<Ticket> update(
        long id, String name, BigDecimal price, int stock
    ){
        validateId(id);
        validatePrice(price);
        Ticket replacement = new Ticket(id, normalizeName(name), price, stock);

        return repo.update(replacement);
    }

    public boolean deleteById(long id){
        validateId(id);
        return repo.deleteById(id);
    }

    // ===== HELPER ======

    private void validatePrice(BigDecimal price) {
        if (price == null || price.compareTo(MIN_TICKET_PRICE) < 0)
            throw new TicketRuleViolationException("Minimum ticket price is IDR 20000");
    }

    private String normalizeName(String name){
        return name == null ? null : name.strip();
    }

    private void validateId(long id){
        if (id <= 0)
            throw new IllegalArgumentException("Ticket ID <= 0");
    }

    // public Ticket create(Ticket ticket) {
    //     if (ticket.id() <= 0)
    //         throw new IllegalArgumentException("Ticket ID must be greater than 0");

    //     boolean isInserted = repo.insertIfAbsent(ticket);
    //     if (!isInserted)
    //         throw new IllegalArgumentException("Ticket with ID" + ticket.id() + " has already exist");

    //     return ticket;
    // }
}
