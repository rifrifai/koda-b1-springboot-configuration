package com.koda.kodaticket.controllers;

import java.net.URI;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.koda.kodaticket.DTOs.SaveTicketRequest;
import com.koda.kodaticket.DTOs.TicketPageResponse;
import com.koda.kodaticket.DTOs.TicketResponse;
import com.koda.kodaticket.Exceptions.TicketRuleViolationException;
import com.koda.kodaticket.services.TicketService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService service;

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> findById(@PathVariable @Positive long id) {
        return ResponseEntity.of(
                service.findById(id).map(TicketResponse::from));
    }

    @GetMapping
    public ResponseEntity<TicketPageResponse> findPage(
            @RequestParam(name = "afterId", defaultValue = "0") @PositiveOrZero long afterId,

            @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(50) int size) {
        var page = service.findPage(afterId, size);
        var response = TicketPageResponse.from(page);
        // var response = service.findAll()
        // .stream()
        // .map(TicketResponse::from)
        // .toList();

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<TicketResponse> create(
            @Valid @RequestBody SaveTicketRequest request) {
        var ticket = service.create(request.name(), request.price(), request.stock());

        URI location = UriComponentsBuilder
                .fromPath("/api/v1/tickets/{id}")
                .buildAndExpand(ticket.id())
                .toUri();
        return ResponseEntity.created(location).body(TicketResponse.from(ticket));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketResponse> update(
            @PathVariable("id") @Positive long id,
            @Valid @RequestBody SaveTicketRequest req) {
        return ResponseEntity.of(service.update(id, req.name(), req.price(), req.stock()).map(TicketResponse::from));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable("id") @Positive long id) {
        boolean deleted = service.deleteById(id);
        return deleted ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @ExceptionHandler(TicketRuleViolationException.class)
    public ResponseEntity<Map<String, String>> handleBusinessRule(TicketRuleViolationException e) {
        return ResponseEntity.status(422).body(Map.of("message", e.getMessage()));
    }

    // @PostMapping
    // public ResponseEntity<TicketResponse> create(@Valid @RequestBody
    // CreateTicketRequest request) {
    // Ticket newTicket = new Ticket(request.id(), request.eventName(),
    // request.price(), request.stock());

    // try {
    // Ticket created = service.create(newTicket);
    // URI location = URI.create("/api/v1/tickets/" + created.id());

    // return ResponseEntity
    // .created(location)
    // .body(TicketResponse.from(newTicket));

    // } catch (IllegalStateException e) {
    // return ResponseEntity.status(HttpStatus.CONFLICT).build();
    // }
    // }

}
