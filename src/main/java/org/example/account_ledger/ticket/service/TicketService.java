package org.example.account_ledger.ticket.service;

import org.example.account_ledger.ticket.Ticket;
import org.example.account_ledger.ticket.TicketRequest;

public interface TicketService {

    void createAccount(TicketRequest request);

    Ticket bookSeat(Long id);

    void bookSeatWithPessimistic(Long seatId);
}
