package com.rayan.tickets.mappers;

import com.rayan.tickets.domain.CreateEventRequest;
import com.rayan.tickets.domain.CreateTicketTypeRequest;
import com.rayan.tickets.domain.dtos.CreateEventRequestDto;
import com.rayan.tickets.domain.dtos.CreateEventResponseDto;
import com.rayan.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.rayan.tickets.domain.entites.Event;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);
}
