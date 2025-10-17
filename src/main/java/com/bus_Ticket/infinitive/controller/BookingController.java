package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.dto.BookingRequestDto;
import com.bus_Ticket.infinitive.dto.BookingResponseDto;
import com.bus_Ticket.infinitive.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // ✅ Save Booking
    @PostMapping("/save")
    public BookingResponseDto saveBooking(@RequestBody BookingRequestDto dto) {
        return bookingService.createBooking(dto);
    }

    // ✅ Get All Bookings
    @GetMapping("/all")
    public List<BookingResponseDto> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // ✅ Get Booking By Id
    @GetMapping("/{id}")
    public BookingResponseDto getBookingById(@PathVariable Long id) {
        return bookingService.getBooking(id);
    }

    // ✅ Cancel Booking
    @PutMapping("/cancel/{id}")
    public BookingResponseDto cancelBooking(@PathVariable Long id) {
        return bookingService.cancelBooking(id);
    }
}
