/*
package com.travel.hotel_service.config;

import com.travel.hotel_service.entity.Hotel;
import com.travel.hotel_service.repository.HotelRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader {

    private final HotelRepository repository;

    public DataLoader(HotelRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void loadData() {
        Hotel h1 = new Hotel();
        h1.setName("City Hotel");
        h1.setAvailable(true);
        h1.setPrice(12000);
        repository.save(h1);

        Hotel h2 = new Hotel();
        h2.setName("Sea View Resort");
        h2.setAvailable(false);
        h2.setPrice(25000);
        repository.save(h2);
    }
}
*/