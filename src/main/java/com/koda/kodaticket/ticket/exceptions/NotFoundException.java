package com.koda.kodaticket.ticket.exceptions;

public class NotFoundException extends RuntimeException{
    public NotFoundException(long id) {
        super("Ticket with ID" + id + "was not found!");
    }
}
