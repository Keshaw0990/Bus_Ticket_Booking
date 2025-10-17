package com.bus_Ticket.infinitive.repo;

import com.bus_Ticket.infinitive.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Ticket findByBookingId(Long bookingId);
}
