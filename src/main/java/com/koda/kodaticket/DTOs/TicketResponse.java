package com.koda.kodaticket.DTOs;

import java.math.BigDecimal;

import com.koda.kodaticket.entities.Ticket;

public record TicketResponse (
    long id,
    String eventName,
    BigDecimal price,
    boolean available
){
    public static TicketResponse from(Ticket ticket){
        return  new TicketResponse(ticket.id(), ticket.eventName(), ticket.price(), ticket.Stock() > 0);
    }
}
