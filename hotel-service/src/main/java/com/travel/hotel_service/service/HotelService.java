package com.travel.hotel_service.service;

import com.travel.hotel_service.entity.Hotel;
import com.travel.hotel_service.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class HotelService {

    private final HotelRepository repository;

    public HotelService(HotelRepository repository) {
        this.repository = repository;
    }

    public Hotel getHotelById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Hotel save(Hotel hotel) {
        return repository.save(hotel);
    }
}

