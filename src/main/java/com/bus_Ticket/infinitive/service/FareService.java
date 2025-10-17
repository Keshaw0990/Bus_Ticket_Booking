package com.bus_Ticket.infinitive.service;

import com.bus_Ticket.infinitive.dto.FareMatrixDto;
import com.bus_Ticket.infinitive.dto.FareCalculationDto;
import com.bus_Ticket.infinitive.entity.FareMatrix;
import com.bus_Ticket.infinitive.entity.Route;
import com.bus_Ticket.infinitive.entity.Stop;
import com.bus_Ticket.infinitive.repo.FareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FareService {

    @Autowired
    private FareRepository fareRepository;

    // Save fare
    public FareMatrix saveFare(FareMatrix fareMatrix) {
        return fareRepository.save(fareMatrix);
    }

    // Get all fares as DTO
    public List<FareMatrixDto> getAllFares() {
        return fareRepository.findAll()
                .stream()
                .map(FareMatrixDto::new)
                .collect(Collectors.toList());
    }

    // Get fare by ID as DTO
    public FareMatrixDto getFareById(Long id) {
        return fareRepository.findById(id)
                .map(FareMatrixDto::new)
                .orElse(null);
    }

    // Get cumulative fare for a stop
    private Double getCumulativeFare(Long routeId, Long stopId) {
        FareMatrix fareMatrix = fareRepository.findByRouteIdAndToStopId(routeId, stopId);
        return fareMatrix != null ? fareMatrix.getFare() : 0.0;
    }

    // Calculate fare between two stops
    public FareCalculationDto calculateFare(Long routeId, Stop fromStop, Stop toStop, Route route) {
        Double fromFare = getCumulativeFare(routeId, fromStop.getId());
        Double toFare = getCumulativeFare(routeId, toStop.getId());
        Double fare = toFare - fromFare;

        return FareCalculationDto.builder()
                .routeName(route.getRouteName())
                .fromStop(fromStop.getStopName())
                .toStop(toStop.getStopName())
                .fare(fare)
                .build();
    }
}
