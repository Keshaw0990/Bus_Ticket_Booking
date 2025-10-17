package com.bus_Ticket.infinitive.service;

import com.bus_Ticket.infinitive.entity.Stop;
import com.bus_Ticket.infinitive.repo.StopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StopService {

    @Autowired
    private StopRepository stopRepository;

    // Save Stop
    public Stop saveStop(Stop stop) {
        return stopRepository.save(stop);
    }

    // Get All Stops
    public List<Stop> getAllStops() {
        return stopRepository.findAll();
    }

    // Get Stop By ID
    public Stop getStopById(Long id) {
        return stopRepository.findById(id).orElse(null);
    }

    // Delete Stop
    public void deleteStop(Long id) {
        stopRepository.deleteById(id);
    }

    // ✅ Get stops by route
    public List<Stop> getStopsByRoute(Long routeId) {
        return stopRepository.findByRouteIdOrderBySequenceNumberAsc(routeId);
    }

    // ✅ Optional: get stops by route name
    public List<Stop> getStopsByRouteName(String routeName) {
        return stopRepository.findStopsByRouteName(routeName);
    }

    // ✅ Get destinations after selected source stop
    public List<Stop> getDestinationsAfterSource(Long routeId, Integer sourceSeq) {
        return stopRepository.findDestinationsAfterSource(routeId, sourceSeq);
    }
}
