package com.rayan.tickets.services;

import com.rayan.tickets.domain.CreateEventRequest;
import com.rayan.tickets.domain.UpdateEventRequest;
import com.rayan.tickets.domain.entites.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface EventService {
    Event createEvent(UUID organizerId, CreateEventRequest event);

    Page<Event> listEvetsForOrganizer(UUID organizerId, Pageable pageable);

    Optional<Event> getEventForOrganizer(UUID organizerId, UUID id);

    Event updateEventForOrganizer(UUID organizerId, UUID id, UpdateEventRequest event);

    void deleteEventForOrganizer(UUID organizerId, UUID id);

    Page<Event> listPublishedEventsForOrganizer(Pageable pageable);

    Page<Event> searchPublishedEventsForOrganizer(String query, Pageable pageable);

    Optional<Event> getPublishedEvent(UUID id);
}
