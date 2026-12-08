package com.koda.kodaticket.ticket.DTOs;

import java.util.List;

import com.koda.kodaticket.ticket.entities.TicketPage;

public record TicketPageResponse(
    List<TicketResponse> items,
    Long nextCursor,
    boolean hasMore
) {
    public static TicketPageResponse from(TicketPage page) {
        List<TicketResponse> items = page.items()
                    .stream()
                    .map(TicketResponse::from)
                    .toList();
        
        return new TicketPageResponse(items, page.nextCursor(), page.hasMore());
    }
}
