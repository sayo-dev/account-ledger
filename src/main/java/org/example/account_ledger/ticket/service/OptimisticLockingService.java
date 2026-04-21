package org.example.account_ledger.ticket.service;

import org.example.account_ledger.ticket.Ticket;
import org.springframework.stereotype.Service;

@Service
public class OptimisticLockingService {


    private final TicketService ticketService;

    public OptimisticLockingService(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public void testOptimisticLocking(Long seatId) throws InterruptedException {
        Thread th1 = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is attempting to book the seat");
                Ticket seat = ticketService.bookSeat(seatId);
                System.out.println(Thread.currentThread().getName() + " successfully booked the seat with version " + seat.getVersion());
            } catch (Exception ex) {
                System.out.println(Thread.currentThread().getName() + " failed : " + ex.getMessage());
            }
        });

        Thread th2 = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is attempting to book the seat");
                Ticket seat = ticketService.bookSeat(seatId);
                System.out.println(Thread.currentThread().getName() + " successfully booked the seat with version " + seat.getVersion());
            } catch (Exception ex) {
                System.out.println(Thread.currentThread().getName() + " failed : " + ex.getMessage());

            }
        });

        th1.start();
        th2.start();
        th1.join(); // ensure th1 completes before proceeding
        th2.join(); // runs after th1 completes
    }
}
