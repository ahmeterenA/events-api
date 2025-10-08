package com.aerenarslanoglu.eventsapi.event.repository;

import com.aerenarslanoglu.eventsapi.event.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
