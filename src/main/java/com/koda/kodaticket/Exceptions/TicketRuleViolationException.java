package com.koda.kodaticket.Exceptions;

public class TicketRuleViolationException extends RuntimeException {
    public TicketRuleViolationException(String message) {
        super(message);
    }
}
