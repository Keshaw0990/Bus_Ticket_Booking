package com.bus_Ticket.infinitive.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class BookingResponseDto {
    private Long bookingId;
    private Long userId;
    private String userName;

    private Long tripId;
    private String routeName;
    private String busNumber;
    private LocalTime departureTime; // ✅ was LocalDateTime
    private LocalTime arrivalTime;   // ✅ was LocalDateTime
    private Long boardingStopId;
    private String boardingStopName;
    private Long droppingStopId;
    private String droppingStopName;

    private Integer seatNumber;
    private Double fare;
    private String paymentStatus;
    private String bookingStatus;
    private LocalDateTime bookedAt;
}
