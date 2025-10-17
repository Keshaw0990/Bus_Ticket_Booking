package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_booking")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_trip_id", nullable = false)
    private Trip trip;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_user_id", nullable = false)
    private User user;

    @Column(name = "col_seat_number", nullable = false)
    private Integer seatNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_boarding_stop_id", nullable = false)
    private Stop boardingStop;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "col_dropping_stop_id", nullable = false)
    private Stop droppingStop;

    @Column(name = "col_fare", nullable = false)
    private Double fare;

    @Enumerated(EnumType.STRING)
    @Column(name = "col_payment_status", nullable = false)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(name = "col_booking_status", nullable = false)
    private BookingStatus bookingStatus = BookingStatus.CONFIRMED;

    @Column(name = "col_booked_at", nullable = false)
    private LocalDateTime bookedAt = LocalDateTime.now();

    public enum PaymentStatus { PENDING, PAID, FAILED, REFUNDED }
    public enum BookingStatus { CONFIRMED, CANCELLED }
}
