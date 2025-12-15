package com.travel.flight_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String flightName;
    private double price;
    private boolean available;
}

