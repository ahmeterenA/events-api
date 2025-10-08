package com.aerenarslanoglu.eventsapi.booking.dto;

import java.time.LocalDateTime;

public record BookingResponse(
        Long id,
        Long eventId,
        Long userId,
        int numberOfTickets,
        LocalDateTime bookingTime
) {
}
