package com.bus_Ticket.infinitive.service;

import com.bus_Ticket.infinitive.entity.Bus;
import com.bus_Ticket.infinitive.repo.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    // Save Bus
    public Bus saveBus(Bus bus) {
        return busRepository.save(bus);
    }

    // Get All Buses
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    // Get Bus By ID
    public Bus getBusById(Long id) {
        return busRepository.findById(id).orElse(null);
    }

    // Delete Bus
    public void deleteBus(Long id) {
        busRepository.deleteById(id);
    }
}
