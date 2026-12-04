package com.koda.kodaticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodaticket.entities.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemoryTicketRepo implements TicketRepository {
    private static final Logger log = LoggerFactory.getLogger(InMemoryTicketRepo.class);

    private final ConcurrentMap<Long, Ticket> tickets = new ConcurrentHashMap<>(
            Map.of(
                1L, new Ticket(1L, "Lengserkan Pascabowo", new BigDecimal("100000"), 3)
            ));

    @PostConstruct 
    void initSeedData(){
        log.info("Ticket repository initialized with {} tickets", tickets.size());
    }

    @PreDestroy 
    public void shutDown(){
        log.info("Ticket repository shutting down..");
    }

    @Override
    public List<Ticket> findAll() {
        return List.copyOf(tickets.values());
    }

    @Override
    public boolean insertIfAbsent(Ticket ticket) {
        return tickets.putIfAbsent(ticket.id(), ticket) == null;
    }

    @Override
    public Optional<Ticket> findById(long id) {
        return Optional.ofNullable(tickets.get(id));
    }

}
