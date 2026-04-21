package org.example.account_ledger.ticket.service;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.account_ledger.exceptions.CustomBadRequestException;
import org.example.account_ledger.ticket.Ticket;
import org.example.account_ledger.ticket.TicketRepository;
import org.example.account_ledger.ticket.TicketRequest;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class TicketServiceImpl implements TicketService {


    @Transactional
//    @Retryable(
//            value = ObjectOptimisticLockingFailureException.class,
//            maxAttempts = 4
//    )
    @Override
    public Ticket bookSeat(Long id) {
        Ticket seat = ticketRepository.findById(id).orElseThrow(() -> new CustomBadRequestException("Seat not available"));

        if (seat.getBooked()) throw new OptimisticLockingFailureException("Seat already booked");

        seat.setBooked(true);


        Ticket ticket = null;
        try {
            ticket = ticketRepository.save(seat);
        } catch (ObjectOptimisticLockingFailureException ex) {
            System.out.println("Conflict detected for entity " + ex.getPersistentClass().getSimpleName()
                    + " with id " + ex.getIdentifier());
        }
        return ticket;

    }

    @Transactional
    @Override
    public void bookSeatWithPessimistic(Long seatId) {

        System.out.println(Thread.currentThread().getName() + " is attempting to fetch the seat");

        //fetch the seat with Pessimistic lock
        Ticket seat = ticketRepository.findByIdAndLock(seatId);

        System.out.println(Thread.currentThread().getName() + " acquired the lock for seat id " + seatId);

        if (seat.getBooked()) {
            System.out.println(Thread.currentThread().getName() + " failed Seat Id " + seatId + " is already booked ");
            throw new RuntimeException("Seat already booked !");
        }
        //booking seat
        System.out.println(Thread.currentThread().getName() + " booking the seat " + seatId);

        seat.setBooked(true);
        //version check will occurs here
        ticketRepository.save(seat);
        System.out.println(Thread.currentThread().getName() + " successfully book the seat with ID " + seatId);
    }

    private final TicketRepository ticketRepository;

    @Override
    public void createAccount(TicketRequest request) {


    }

    @PostConstruct
    void init() {
        for (int i = 0; i < 3; i++) {
            if (ticketRepository.count() > 3) {
                System.out.println("Ticket already exist");
            } else {
                Ticket ticket = Ticket.builder()
                        .name(i + "ticket")
                        .booked(false)
                        .build();
                ticketRepository.save(ticket);

            }
        }
    }
}
