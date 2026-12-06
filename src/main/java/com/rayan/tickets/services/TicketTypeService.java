package com.rayan.tickets.services;

import com.rayan.tickets.domain.entites.Ticket;

import java.util.UUID;

public interface TicketTypeService {
    Ticket purchaseTicket(UUID userId, UUID ticketTypeId);
}