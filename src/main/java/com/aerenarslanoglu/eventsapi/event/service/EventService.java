package com.aerenarslanoglu.eventsapi.event.service;

import com.aerenarslanoglu.eventsapi.event.dto.CreateEventRequest;
import com.aerenarslanoglu.eventsapi.event.dto.EventResponse;
import com.aerenarslanoglu.eventsapi.event.entity.Event;
import com.aerenarslanoglu.eventsapi.event.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public EventResponse createEvent(CreateEventRequest request) {
        Event event = Event.builder()
                .name(request.name())
                .date(request.date())
                .location(request.location())
                .totalTickets(request.totalTickets())
                .availableTickets(request.totalTickets())
                .build();
        event = eventRepository.save(event);
        return mapToEventResponse(event);
    }

    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::mapToEventResponse)
                .collect(Collectors.toList());
    }

    public EventResponse getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return mapToEventResponse(event);
    }

    private EventResponse mapToEventResponse(Event event) {
        return new EventResponse(
                event.getId(),
                event.getName(),
                event.getDate(),
                event.getLocation(),
                event.getTotalTickets(),
                event.getAvailableTickets()
        );
    }
}
