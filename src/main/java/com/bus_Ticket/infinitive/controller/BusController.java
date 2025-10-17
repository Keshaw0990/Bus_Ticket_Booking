package com.bus_Ticket.infinitive.controller;

import com.bus_Ticket.infinitive.entity.Bus;
import com.bus_Ticket.infinitive.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bus")
public class BusController {

    @Autowired
    private BusService busService;

    // ✅ Save Bus
    @PostMapping("/save")
    public Bus saveBus(@RequestBody Bus bus) {
        return busService.saveBus(bus);
    }

    // ✅ Get All Buses
    @GetMapping("/all")
    public List<Bus> getAllBuses() {
        return busService.getAllBuses();
    }

    // ✅ Get Bus by ID
    @GetMapping("/{id}")
    public Bus getBusById(@PathVariable Long id) {
        return busService.getBusById(id);
    }

    // ✅ Delete Bus
    @DeleteMapping("/{id}")
    public String deleteBus(@PathVariable Long id) {
        busService.deleteBus(id);
        return "Bus with id " + id + " deleted successfully.";
    }
}
