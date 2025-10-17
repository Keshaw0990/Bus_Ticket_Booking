package com.bus_Ticket.infinitive.dto;

import lombok.Data;

@Data
public class BookingRequestDto {
    private Long tripId;
    private Long userId;
    private Long boardingStopId;
    private Long droppingStopId;
    private Integer seatNumber;
    private String paymentStatus; // optional: PAID, PENDING, etc.
}
