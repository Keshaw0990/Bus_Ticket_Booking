package com.bus_Ticket.infinitive.repo;

import com.bus_Ticket.infinitive.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // ✅ Custom finder for WhatsApp number
    User findByWhatsappNumber(String whatsappNumber);
}
