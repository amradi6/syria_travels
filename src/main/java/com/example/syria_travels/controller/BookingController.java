package com.example.syria_travels.controller;

import com.example.syria_travels.model.dto.BookingRequestDto;
import com.example.syria_travels.service.BookingService;
import com.example.syria_travels.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private SeatService seatService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/available-seats/{routeId}")
    public ResponseEntity<?> getAvailableSeats(@PathVariable Long routeId) {
        return ResponseEntity.ok(seatService.getAvailableSeats(routeId));
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookSeat(@RequestBody BookingRequestDto dto) {
        try {
            String message = bookingService.bookSeat(
                    dto.getUserId(),
                    dto.getTripId(),
                    dto.getSeatNumber(),
                    dto.getPaymentMethod()
            );
            return ResponseEntity.ok(message);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
