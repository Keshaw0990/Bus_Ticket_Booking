package com.bus_Ticket.infinitive.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pk_id")
    private Long id;

    @Column(name = "col_full_name", nullable = false)
    private String fullName;

    @Column(name = "col_email", nullable = false, unique = true)
    private String email;

    @Column(name = "col_whatsapp_number", nullable = false, unique = true)
    private String whatsappNumber;

    @Column(name = "col_created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }
}
