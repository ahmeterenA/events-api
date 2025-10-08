package com.aerenarslanoglu.eventsapi.booking.repository;

import com.aerenarslanoglu.eventsapi.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
