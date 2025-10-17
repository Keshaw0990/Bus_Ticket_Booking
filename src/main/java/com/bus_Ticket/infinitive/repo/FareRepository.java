package com.bus_Ticket.infinitive.repo;

import com.bus_Ticket.infinitive.entity.FareMatrix;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FareRepository extends JpaRepository<FareMatrix, Long> {
    FareMatrix findByRouteIdAndToStopId(Long routeId, Long toStopId);
}
