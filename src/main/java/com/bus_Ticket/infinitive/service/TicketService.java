package com.bus_Ticket.infinitive.service;

import com.bus_Ticket.infinitive.entity.Booking;
import com.bus_Ticket.infinitive.entity.Ticket;
import com.bus_Ticket.infinitive.repo.BookingRepository;
import com.bus_Ticket.infinitive.repo.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private BookingRepository bookingRepository;

    // ✅ Issue Ticket only if payment is PAID
    public Ticket issueTicket(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getPaymentStatus() != Booking.PaymentStatus.PAID) {
            throw new RuntimeException("Ticket cannot be issued. Payment not completed.");
        }

        Ticket ticket = Ticket.builder()
                .booking(booking)
                .qrCode(UUID.randomUUID().toString()) // Generate unique QR
                .isValid(true)
                .build();

        return ticketRepository.save(ticket);
    }

    // ✅ Validate Ticket
    public boolean validateTicket(Long ticketId) {
        Optional<Ticket> ticket = ticketRepository.findById(ticketId);
        return ticket.isPresent() && ticket.get().getIsValid();
    }

    // ✅ Invalidate Ticket
    public void invalidateTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setIsValid(false);
        ticketRepository.save(ticket);
    }
}
