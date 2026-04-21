package org.example.account_ledger.ticket;

import org.example.account_ledger.ticket.service.OptimisticLockingService;
import org.example.account_ledger.ticket.service.PessimisticLockingService;
import org.example.account_ledger.ticket.service.TicketService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TicketController {

    private final OptimisticLockingService optimisticLockingService;
    private final PessimisticLockingService pessimisticLockingService;

    public TicketController(OptimisticLockingService ticketService, PessimisticLockingService pessimisticLockingService) {
        this.optimisticLockingService = ticketService;
        this.pessimisticLockingService = pessimisticLockingService;
    }

    @PostMapping("/book-seat/{id}")
    public ResponseEntity<String> bookSeat(@PathVariable Long id) throws InterruptedException {
        optimisticLockingService.testOptimisticLocking(id);
        return ResponseEntity.ok("Success");

    }

    @PostMapping("/book-seat-pessimistic/{id}")
    public ResponseEntity<String> bookSeatPessimistic(@PathVariable Long id) throws InterruptedException {
        pessimisticLockingService.testPessimisticLocking(id);
        return ResponseEntity.ok("Success");

    }
}
