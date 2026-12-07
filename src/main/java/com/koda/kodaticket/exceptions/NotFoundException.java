package com.koda.kodaticket.exceptions;

public class NotFoundException extends RuntimeException{
    public NotFoundException(long id) {
        super("Ticket with ID" + id + "was not found!");
    }
}
