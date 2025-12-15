package com.travel.flight_service.service;

import com.travel.flight_service.entity.Flight;
import com.travel.flight_service.repository.FlightRepository;
import org.springframework.stereotype.Service;

@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    public Flight getFlight(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
    }

    public Flight createFlight(Flight flight) {
        return repository.save(flight);
    }
}

