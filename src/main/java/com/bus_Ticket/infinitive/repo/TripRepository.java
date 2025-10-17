package com.bus_Ticket.infinitive.repo;

import com.bus_Ticket.infinitive.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {
    List<Trip> findByRouteId(Long routeId);
    List<Trip> findByBusId(Long busId);
}
