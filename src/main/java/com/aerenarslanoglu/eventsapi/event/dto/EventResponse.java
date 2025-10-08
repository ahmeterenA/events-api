package com.aerenarslanoglu.eventsapi.event.dto;

import java.time.LocalDateTime;

public record EventResponse(
        Long id,
        String name,
        LocalDateTime date,
        String location,
        int totalTickets,
        int availableTickets
) {
}
