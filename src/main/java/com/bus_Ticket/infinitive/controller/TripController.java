package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.dto.TripDto;
import com.bus_Ticket.infinitive.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    @Autowired
    private TripService tripService;

    @PostMapping("/save")
    public TripDto createTrip(@RequestBody TripDto dto) {
        return tripService.createTrip(dto);
    }

    @GetMapping("/all")
    public List<TripDto> getAllTrips() {
        return tripService.getAllTrips();
    }

    @GetMapping("/route/{routeId}")
    public List<TripDto> getTripsByRoute(@PathVariable Long routeId) {
        return tripService.getTripsByRoute(routeId);
    }

    @GetMapping("/bus/{busId}")
    public List<TripDto> getTripsByBus(@PathVariable Long busId) {
        return tripService.getTripsByBus(busId);
    }
}
