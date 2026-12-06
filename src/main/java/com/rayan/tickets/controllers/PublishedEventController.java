package com.rayan.tickets.controllers;

import com.rayan.tickets.domain.dtos.GetPublishedEventDetailsResponseDto;
import com.rayan.tickets.domain.dtos.ListPublishedEventResponseDto;
import com.rayan.tickets.domain.entites.Event;
import com.rayan.tickets.mappers.EventMapper;
import com.rayan.tickets.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/published-events")
@RequiredArgsConstructor
public class PublishedEventController {

    private final EventService eventService;
    private final EventMapper eventMapper;

    @GetMapping
    public ResponseEntity<Page<ListPublishedEventResponseDto>> listPublishedEvents(@RequestParam(required = false) String q, Pageable pageable) {
        Page<Event> events;

        if (q != null && !q.trim().isEmpty()) {
            events = eventService.searchPublishedEventsForOrganizer(q, pageable);
        } else {
            events = eventService.listPublishedEventsForOrganizer(pageable);
        }

        return ResponseEntity.ok(events.map(eventMapper::toListPublishedEventResponseDto));
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<GetPublishedEventDetailsResponseDto> listPublishedEvents(@PathVariable UUID eventId) {
        return eventService.getPublishedEvent(eventId)
                .map(eventMapper::toGetPublishedEventDetailsResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }
}
