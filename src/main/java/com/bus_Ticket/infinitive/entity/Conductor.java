package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_conductor")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @Column(name = "col_full_name", nullable = false)
    private String fullName;

    @Column(name = "col_employee_code", unique = true, nullable = false)
    private String employeeCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_assigned_route_pk_route", nullable = false)
    private Route assignedRoute;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_assigned_bus_pk_bus", nullable = false)
    private Bus assignedBus;
}
