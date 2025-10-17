package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_bus")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @Column(name = "col_bus_number", unique = true, nullable = false)
    private String busNumber;
}
