package com.bus_Ticket.infinitive.dto;

import lombok.Data;

@Data
public class RouteDto {
    private Long id;
    private String source;
    private String destination;
    private double fare;
    private Long busId; // store the ID of the bus
}