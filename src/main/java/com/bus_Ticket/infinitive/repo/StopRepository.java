package com.bus_Ticket.infinitive.repo;

import com.bus_Ticket.infinitive.entity.Stop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface StopRepository extends JpaRepository<Stop, Long> {

    // ✅ Get all stops for a route (by routeId)
    List<Stop> findByRouteIdOrderBySequenceNumberAsc(Long routeId);

    // ✅ Optional: get stops by route name
    @Query("SELECT s FROM Stop s WHERE s.route.routeName = :routeName ORDER BY s.sequenceNumber ASC")
    List<Stop> findStopsByRouteName(String routeName);

    // ✅ Get destination stops after a specific source stop
    @Query("SELECT s FROM Stop s WHERE s.route.id = :routeId AND s.sequenceNumber > :sourceSeq ORDER BY s.sequenceNumber ASC")
    List<Stop> findDestinationsAfterSource(Long routeId, Integer sourceSeq);
}
