package com.rayan.tickets.controllers;

import com.rayan.tickets.domain.CreateEventRequest;
import com.rayan.tickets.domain.UpdateEventRequest;
import com.rayan.tickets.domain.dtos.*;
import com.rayan.tickets.domain.entites.Event;
import com.rayan.tickets.mappers.EventMapper;
import com.rayan.tickets.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static com.rayan.tickets.utill.JwtUtil.parseUserId;

@RestController
@RequestMapping(path = "/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;
    private final EventMapper eventMapper;

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(@AuthenticationPrincipal Jwt jwt,
                                                              @Valid @RequestBody CreateEventRequestDto eventRequest) {
        CreateEventRequest createEventRequest = eventMapper.fromDto(eventRequest);

        Event event = eventService.createEvent(parseUserId(jwt), createEventRequest);
        CreateEventResponseDto createEventResponseDto = eventMapper.toDto(event);

        return new ResponseEntity<>(createEventResponseDto, HttpStatus.CREATED);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<UpdateEventResponseDto> updateEvent(@AuthenticationPrincipal Jwt jwt,
                                                              @PathVariable UUID eventId,
                                                              @Valid @RequestBody UpdateEventRequestDto eventRequest) {
        UpdateEventRequest updateEventRequest = eventMapper.fromDto(eventRequest);

        Event event = eventService.updateEventForOrganizer(parseUserId(jwt), eventId, updateEventRequest);
        UpdateEventResponseDto updateEventResponseDto = eventMapper.toUpdateEventResponseDto(event);

        return ResponseEntity.ok(updateEventResponseDto);
    }

    @GetMapping
    public ResponseEntity<Page<ListEventResponseDto>> listEvents(@AuthenticationPrincipal Jwt jwt, Pageable pageable) {

        Page<Event> events = eventService.listEvetsForOrganizer(parseUserId(jwt), pageable);
        return ResponseEntity.ok(events.map(eventMapper::toListEventResponseDto));
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<GetEventDetailsResponseDto> getOrganizerEventDetails(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID eventId) {

        return eventService.getEventForOrganizer(parseUserId(jwt), eventId)
                .map(eventMapper::toGetEventDetailsResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID eventId) {
        eventService.deleteEventForOrganizer(parseUserId(jwt), eventId);
        return ResponseEntity.noContent().build();
    }
}
