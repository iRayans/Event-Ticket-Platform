package com.rayan.tickets.controllers;

import com.rayan.tickets.domain.CreateEventRequest;
import com.rayan.tickets.domain.dtos.CreateEventRequestDto;
import com.rayan.tickets.domain.dtos.CreateEventResponseDto;
import com.rayan.tickets.domain.dtos.ListEventResponseDto;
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

@RestController
@RequestMapping(path = "api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;
    private final EventMapper eventMapper;

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(@AuthenticationPrincipal Jwt jwt,
                                                              @Valid @RequestBody CreateEventRequestDto eventRequest) {
        CreateEventRequest createEventRequest = eventMapper.fromDto(eventRequest);
        UUID userId = UUID.fromString(jwt.getSubject());

        Event event = eventService.createEvent(userId, createEventRequest);
        CreateEventResponseDto createEventResponseDto = eventMapper.toDto(event);

        return new ResponseEntity<>(createEventResponseDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<ListEventResponseDto>> listEvents(@AuthenticationPrincipal Jwt jwt, Pageable pageable) {

        UUID userId = UUID.fromString(jwt.getSubject());

        Page<Event> events = eventService.listEvetsForOrganizer(userId, pageable);
        return ResponseEntity.ok(events.map(eventMapper::toListEventResponseDto));
    }
}
