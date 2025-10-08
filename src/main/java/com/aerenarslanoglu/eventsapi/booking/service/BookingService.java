package com.aerenarslanoglu.eventsapi.booking.service;

import com.aerenarslanoglu.eventsapi.booking.dto.BookingResponse;
import com.aerenarslanoglu.eventsapi.booking.dto.CreateBookingRequest;
import com.aerenarslanoglu.eventsapi.booking.entity.Booking;
import com.aerenarslanoglu.eventsapi.booking.repository.BookingRepository;
import com.aerenarslanoglu.eventsapi.event.entity.Event;
import com.aerenarslanoglu.eventsapi.event.repository.EventRepository;
import com.aerenarslanoglu.eventsapi.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;

    @Transactional
    public BookingResponse createBooking(CreateBookingRequest request) {
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Event event = eventRepository.findById(request.eventId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (event.getAvailableTickets() < request.numberOfTickets()) {
            throw new RuntimeException("Not enough tickets available");
        }

        event.setAvailableTickets(event.getAvailableTickets() - request.numberOfTickets());
        eventRepository.save(event);

        Booking booking = Booking.builder()
                .user(currentUser)
                .event(event)
                .numberOfTickets(request.numberOfTickets())
                .bookingTime(LocalDateTime.now())
                .build();

        booking = bookingRepository.save(booking);
        return mapToBookingResponse(booking);
    }

    private BookingResponse mapToBookingResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getEvent().getId(),
                booking.getUser().getId(),
                booking.getNumberOfTickets(),
                booking.getBookingTime()
        );
    }
}
