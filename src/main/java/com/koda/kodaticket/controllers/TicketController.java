package com.koda.kodaticket.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodaticket.DTOs.CreateTicketRequest;
import com.koda.kodaticket.DTOs.TicketResponse;
import com.koda.kodaticket.entities.Ticket;
import com.koda.kodaticket.services.TicketService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
@Validated
public class TicketController {
    private final TicketService service;

    @GetMapping
    public ResponseEntity<List<TicketResponse>> getAll() {
        var response = service.findAll()
                .stream()
                .map(TicketResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<TicketResponse> findById(@PathVariable @Positive long id) {
        return ResponseEntity.of(
                service.findById(id).map(TicketResponse::from));
    }

    @PostMapping
    public ResponseEntity<TicketResponse> create(@Valid @RequestBody CreateTicketRequest request) {
        Ticket newTicket = new Ticket(request.id(), request.eventName(), request.price(), request.stock());

        try {
            Ticket created = service.create(newTicket);
            URI location = URI.create("/api/v1/tickets/" + created.id());

            return ResponseEntity
                    .created(location)
                    .body(TicketResponse.from(newTicket));

        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

}
