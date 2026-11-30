package com.rayan.tickets.services;

import com.rayan.tickets.domain.CreateEventRequest;
import com.rayan.tickets.domain.entites.Event;

import java.util.UUID;

public interface EventService {
    Event createEvent(UUID organizerId, CreateEventRequest event);

}
