package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.entity.Route;
import com.bus_Ticket.infinitive.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    // Save Route
    @PostMapping("/save")
    public Route saveRoute(@RequestBody Route route) {
        return routeService.saveRoute(route);
    }

    // Get All Routes
    @GetMapping("/all")
    public List<Route> getAllRoutes() {
        return routeService.getAllRoutes();
    }
}
