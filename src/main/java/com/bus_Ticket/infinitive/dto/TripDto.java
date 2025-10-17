package com.bus_Ticket.infinitive.dto;

import com.bus_Ticket.infinitive.entity.Trip.TripStatus;
import lombok.*;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripDto {
    private Long id;
    private Long busId;
    private Long routeId;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private TripStatus status;
}
