package com.aerenarslanoglu.eventsapi.booking.dto;

public record CreateBookingRequest(
        Long eventId,
        int numberOfTickets
) {
}
