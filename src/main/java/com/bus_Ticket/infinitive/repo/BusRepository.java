package com.bus_Ticket.infinitive.repo;

import com.bus_Ticket.infinitive.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Long> {
}
