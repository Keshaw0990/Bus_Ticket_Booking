package com.bus_Ticket.infinitive.dto;

import com.bus_Ticket.infinitive.entity.FareMatrix;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FareMatrixDto {
    private Long id;
    private String routeName;
    private String toStop;
    private Double fare;

    public FareMatrixDto(FareMatrix fareMatrix) {
        this.id = fareMatrix.getId();
        this.routeName = fareMatrix.getRoute() != null ? fareMatrix.getRoute().getRouteName() : null;
        this.toStop = fareMatrix.getToStop() != null ? fareMatrix.getToStop().getStopName() : null;
        this.fare = fareMatrix.getFare();
    }
}
