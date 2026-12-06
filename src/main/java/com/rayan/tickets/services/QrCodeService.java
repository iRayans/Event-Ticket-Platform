package com.rayan.tickets.services;

import com.rayan.tickets.domain.entites.QrCode;
import com.rayan.tickets.domain.entites.Ticket;

import java.util.UUID;

public interface QrCodeService {

    QrCode generateQrCode(Ticket ticket);

    byte[] getQrCodeImageForUserAndTicket(UUID userId, UUID ticketId);
}
