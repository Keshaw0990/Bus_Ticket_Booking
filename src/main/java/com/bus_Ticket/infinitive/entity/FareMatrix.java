package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_fare_matrix")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FareMatrix {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_route_id", nullable = false)
    private Route route;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_to_stop_id", nullable = false)
    private Stop toStop;

    @Column(name = "col_fare", nullable = false)
    private Double fare; // cumulative fare
}
