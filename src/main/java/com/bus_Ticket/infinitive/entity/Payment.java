package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_payment")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    // Relationship with Booking
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_booking_pk_booking", nullable = false)
    private Booking booking;

    @Column(name = "col_amount", nullable = false)
    private Double amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "col_payment_mode", nullable = false)
    private PaymentMode paymentMode;

    @Column(name = "col_transaction_id", unique = true)
    private String transactionId;

    @Column(name = "col_payment_time", nullable = false)
    private LocalDateTime paymentTime = LocalDateTime.now();

    public enum PaymentMode {
        CASH, CREDIT_CARD, DEBIT_CARD, NET_BANKING, UPI
    }
}
