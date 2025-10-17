package com.bus_Ticket.infinitive.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FareCalculationDto {
    private String routeName;
    private String fromStop;
    private String toStop;
    private Double fare;
}
