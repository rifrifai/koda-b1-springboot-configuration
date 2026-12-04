package com.koda.kodaticket.DTOs;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateTicketRequest(
    @Positive (message = "Ticket ID must be greater than 0")
    long id,
    @NotBlank (message = "Event name required")
    String eventName,
    @NotNull (message = "Price required")
    @DecimalMin (value = "0.0", inclusive = false, message = "Price <= 0")
    BigDecimal price,
    @Min (value = 0, message = "Ticket stock must be greater or equal than 0")
    int stock
) {
    
}
