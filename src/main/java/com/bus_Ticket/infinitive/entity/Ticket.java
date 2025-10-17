package com.bus_Ticket.infinitive.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_ticket")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @OneToOne
    @JoinColumn(name = "col_booking_pk_booking", nullable = false)
    private Booking booking;

    @Column(name = "col_qr_code")
    private String qrCode; // UUID or Base64

    @Column(name = "col_is_valid", nullable = false)
    private Boolean isValid = true;

    @Column(name = "col_issued_at", nullable = false)
    private LocalDateTime issuedAt = LocalDateTime.now();
}
