package com.bus_Ticket.infinitive.service;

import com.bus_Ticket.infinitive.dto.TripDto;
import com.bus_Ticket.infinitive.entity.Bus;
import com.bus_Ticket.infinitive.entity.Route;
import com.bus_Ticket.infinitive.entity.Trip;
import com.bus_Ticket.infinitive.entity.Trip.TripStatus;
import com.bus_Ticket.infinitive.repo.BusRepository;
import com.bus_Ticket.infinitive.repo.RouteRepository;
import com.bus_Ticket.infinitive.repo.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TripService {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private RouteRepository routeRepository;

    // ✅ Create Trip
    public TripDto createTrip(TripDto dto) {
        Bus bus = busRepository.findById(dto.getBusId())
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        Route route = routeRepository.findById(dto.getRouteId())
                .orElseThrow(() -> new RuntimeException("Route not found"));

        Trip trip = Trip.builder()
                .bus(bus)
                .route(route)
                .departureTime(dto.getDepartureTime())
                .arrivalTime(dto.getArrivalTime())
                .status(dto.getStatus() != null ? dto.getStatus() : TripStatus.SCHEDULED)
                .build();

        Trip saved = tripRepository.save(trip);
        return mapToDto(saved);
    }

    // ✅ Get all trips
    public List<TripDto> getAllTrips() {
        return tripRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ Get trips by route
    public List<TripDto> getTripsByRoute(Long routeId) {
        return tripRepository.findByRouteId(routeId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ Get trips by bus
    public List<TripDto> getTripsByBus(Long busId) {
        return tripRepository.findByBusId(busId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    // ✅ Map entity to DTO
    private TripDto mapToDto(Trip trip) {
        return TripDto.builder()
                .id(trip.getId())
                .busId(trip.getBus().getId())
                .routeId(trip.getRoute().getId())
                .departureTime(trip.getDepartureTime())
                .arrivalTime(trip.getArrivalTime())
                .status(trip.getStatus())
                .build();
    }
}
