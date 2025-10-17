package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_route")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @Column(name = "col_route_name", nullable = false)
    private String routeName;

    @Column(name = "col_source", nullable = false)
    private String source;

    @Column(name = "col_destination", nullable = false)
    private String destination;

    @Column(name = "col_distance_km", nullable = false)
    private Double distanceKm;
}
