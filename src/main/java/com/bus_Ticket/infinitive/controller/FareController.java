package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.dto.FareMatrixDto;
import com.bus_Ticket.infinitive.dto.FareCalculationDto;
import com.bus_Ticket.infinitive.entity.FareMatrix;
import com.bus_Ticket.infinitive.entity.Route;
import com.bus_Ticket.infinitive.entity.Stop;
import com.bus_Ticket.infinitive.service.FareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fares")
public class FareController {

    @Autowired
    private FareService fareService;

    // Save Fare
    @PostMapping("/save")
    public FareMatrix saveFare(@RequestBody FareMatrix fare) {
        return fareService.saveFare(fare);
    }

    // Get all Fares (DTO response)
    @GetMapping("/all")
    public List<FareMatrixDto> getAllFares() {
        return fareService.getAllFares();
    }

    // Get fare by ID (DTO response)
    @GetMapping("/{id}")
    public FareMatrixDto getFareById(@PathVariable Long id) {
        return fareService.getFareById(id);
    }

    // Calculate fare between two stops
    @GetMapping("/calculate")
    public FareCalculationDto calculateFare(
            @RequestParam Long routeId,
            @RequestParam Long fromStopId,
            @RequestParam Long toStopId) {

        // You can fetch Route and Stop entities from DB here
        Route route = new Route(); // fetch from repository in real code
        Stop fromStop = new Stop(); // fetch from repository
        Stop toStop = new Stop(); // fetch from repository

        fromStop.setId(fromStopId);
        toStop.setId(toStopId);
        route.setId(routeId);
        route.setRouteName("Sample Route"); // optional name

        return fareService.calculateFare(routeId, fromStop, toStop, route);
    }
}
