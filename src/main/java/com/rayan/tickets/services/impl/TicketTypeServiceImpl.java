package com.rayan.tickets.services.impl;

import com.rayan.tickets.domain.entites.Ticket;
import com.rayan.tickets.domain.entites.TicketStatusEnum;
import com.rayan.tickets.domain.entites.TicketType;
import com.rayan.tickets.domain.entites.User;
import com.rayan.tickets.excpetions.TicketTypeNotFoundException;
import com.rayan.tickets.excpetions.TicketsSoldOutException;
import com.rayan.tickets.excpetions.UserNotFoundException;
import com.rayan.tickets.repositories.TicketRepository;
import com.rayan.tickets.repositories.TicketTypeRepository;
import com.rayan.tickets.repositories.UserRepository;
import com.rayan.tickets.services.QrCodeService;
import com.rayan.tickets.services.TicketTypeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketTypeServiceImpl implements TicketTypeService {

    private final UserRepository userRepository;
    private final TicketTypeRepository ticketTypeRepository;
    private final TicketRepository ticketRepository;
    private final QrCodeService qrCodeService;

    @Override
    @Transactional
    public Ticket purchaseTicket(UUID userId, UUID ticketTypeId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(
                String.format("User with ID %s was not found", userId)
        ));

        TicketType ticketType = ticketTypeRepository.findByIdWithLock(ticketTypeId)
                .orElseThrow(() -> new TicketTypeNotFoundException(
                        String.format("Ticket type with ID %s was not found", ticketTypeId)
                ));

        int purchasedTickets = ticketRepository.countByTicketTypeId(ticketType.getId());
        Integer totalAvailable = ticketType.getTotalAvailable();

        if (purchasedTickets + 1 > totalAvailable) {
            throw new TicketsSoldOutException();
        }

        Ticket ticket = new Ticket();
        ticket.setStatus(TicketStatusEnum.PURCHASED);
        ticket.setTicketType(ticketType);
        ticket.setPurchaser(user);

        Ticket savedTicket = ticketRepository.save(ticket);
        qrCodeService.generateQrCode(savedTicket);

        return ticketRepository.save(savedTicket);
    }
}
