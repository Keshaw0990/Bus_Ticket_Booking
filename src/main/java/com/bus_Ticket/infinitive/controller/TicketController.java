package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.entity.Ticket;
import com.bus_Ticket.infinitive.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    // ✅ Issue a ticket (only if payment is PAID)
    @PostMapping("/issue/{bookingId}")
    public Ticket issueTicket(@PathVariable Long bookingId) {
        return ticketService.issueTicket(bookingId);
    }



    // ✅ Validate a ticket (for QR scan, etc.)
    @GetMapping("/validate/{ticketId}")
    public boolean validateTicket(@PathVariable Long ticketId) {
        return ticketService.validateTicket(ticketId);
    }

    // ✅ Invalidate ticket (after journey/cancel)
    @PutMapping("/invalidate/{ticketId}")
    public String invalidateTicket(@PathVariable Long ticketId) {
        ticketService.invalidateTicket(ticketId);
        return "Ticket invalidated successfully!";
    }
}
