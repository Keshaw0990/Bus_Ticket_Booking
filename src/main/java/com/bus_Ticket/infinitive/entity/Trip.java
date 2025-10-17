package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "tb_trip")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "col_bus_id", nullable = false)
    private Bus bus;

    @ManyToOne
    @JoinColumn(name = "col_route_id", nullable = false)
    private Route route;

    @Column(name = "col_departure_time", nullable = false)
    private LocalTime departureTime;

    @Column(name = "col_arrival_time", nullable = false)
    private LocalTime arrivalTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "col_status", nullable = false)
    private TripStatus status;


    public enum TripStatus {
        SCHEDULED,
        RUNNING,
        COMPLETED,
        CANCELLED
    }
}
