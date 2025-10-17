package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.entity.Stop;
import com.bus_Ticket.infinitive.service.StopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stops")
public class StopController {

    @Autowired
    private StopService stopService;

    @PostMapping("/save")
    public Stop saveStop(@RequestBody Stop stop) {
        return stopService.saveStop(stop);
    }

    @GetMapping("/all")
    public List<Stop> getAllStops() {
        return stopService.getAllStops();
    }

    @GetMapping("/{id}")
    public Stop getStopById(@PathVariable Long id) {
        return stopService.getStopById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStop(@PathVariable Long id) {
        stopService.deleteStop(id);
        return "Stop with id " + id + " deleted successfully.";
    }

    // ✅ Get all stops (boarding points) for a route
    @GetMapping("/byRoute/{routeId}")
    public List<Stop> getStopsByRoute(@PathVariable Long routeId) {
        return stopService.getStopsByRoute(routeId);
    }

    // ✅ Optional: Get all stops by route name
    @GetMapping("/byRouteName/{routeName}")
    public List<Stop> getStopsByRouteName(@PathVariable String routeName) {
        return stopService.getStopsByRouteName(routeName);
    }

    // ✅ Get all destination stops after selected source
    @GetMapping("/destinations/{routeId}/{sourceSeq}")
    public List<Stop> getDestinationsAfterSource(@PathVariable Long routeId, @PathVariable Integer sourceSeq) {
        return stopService.getDestinationsAfterSource(routeId, sourceSeq);
    }
}
