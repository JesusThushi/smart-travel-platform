package com.travel.booking_service.controller;

import com.travel.booking_service.dto.BookingRequest;
import com.travel.booking_service.dto.UserDto;
import com.travel.booking_service.service.UserClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final UserClientService userClientService;

    public BookingController(UserClientService userClientService) {
        this.userClientService = userClientService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createBooking(@RequestBody BookingRequest request) {

        UserDto user = userClientService.getUserById(request.getUserId());
        if (user == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        return ResponseEntity.ok("Booking created for " + user.getName());
    }
}
