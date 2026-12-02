package com.rayan.tickets.services;

import com.rayan.tickets.domain.CreateEventRequest;
import com.rayan.tickets.domain.entites.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface EventService {
    Event createEvent(UUID organizerId, CreateEventRequest event);

    Page<Event> listEvetsForOrganizer(UUID organizerId, Pageable pageable);

}
