package com.travel.flight_service.controller;

import com.travel.flight_service.entity.Flight;
import com.travel.flight_service.service.FlightService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @PostMapping
    public Flight create(@RequestBody Flight flight) {
        return service.createFlight(flight);
    }

    @GetMapping("/{id}")
    public Flight getFlight(@PathVariable Long id) {
        return service.getFlight(id);
    }
}

