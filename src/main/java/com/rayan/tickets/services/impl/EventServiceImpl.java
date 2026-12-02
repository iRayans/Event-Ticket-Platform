package com.rayan.tickets.services.impl;

import com.rayan.tickets.domain.CreateEventRequest;
import com.rayan.tickets.domain.entites.Event;
import com.rayan.tickets.domain.entites.TicketType;
import com.rayan.tickets.domain.entites.User;
import com.rayan.tickets.excpetions.UserNotFoundException;
import com.rayan.tickets.repositories.EventRepository;
import com.rayan.tickets.repositories.UserRepository;
import com.rayan.tickets.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    @Override
    public Event createEvent(UUID organizerId, CreateEventRequest event) {
        User organizer = userRepository.findById(organizerId)
                .orElseThrow(() -> new UserNotFoundException(String.format("User with id %s not found", organizerId)));

        Event eventToCrate = new Event();

        List<TicketType> ticketTypesToCreate = event.getTicketTypes().stream().map(ticketType -> {
            TicketType ticketTypeToCreate = new TicketType();
            ticketTypeToCreate.setName(ticketType.getName());
            ticketTypeToCreate.setDescription(ticketType.getDescription());
            ticketTypeToCreate.setPrice(ticketType.getPrice());
            ticketTypeToCreate.setTotalAvailable(ticketType.getTotalAvailable());
            ticketTypeToCreate.setEvent(eventToCrate);
            return ticketTypeToCreate;
        }).toList();


        eventToCrate.setName(event.getName());
        eventToCrate.setStart(event.getStart());
        eventToCrate.setEnd(event.getEnd());
        eventToCrate.setVenue(event.getVenue());
        eventToCrate.setSalesStart(event.getSalesStart());
        eventToCrate.setSalesEnd(event.getSalesEnd());
        eventToCrate.setStatus(event.getStatus());
        eventToCrate.setOrganizer(organizer);
        eventToCrate.setTicketTypes(ticketTypesToCreate);

        return eventRepository.save(eventToCrate);

    }

    @Override
    public Page<Event> listEvetsForOrganizer(UUID organizerId, Pageable pageable) {
        Page<Event> findByOrganizerId = eventRepository.findByOrganizerId(organizerId, pageable);
        return eventRepository.findByOrganizerId(organizerId, pageable);
    }
}
