package com.koda.kodaticket.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodaticket.DTOs.TicketResponse;
import com.koda.kodaticket.services.TicketService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
@Validated
public class TicketController {
    private final TicketService service;

    @GetMapping()
    public ResponseEntity<List<TicketResponse>> getAll() {
        var response = service.findAll()
                .stream()
                .map(TicketResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }

}
