package com.example.syria_travels.controller;

import com.example.syria_travels.model.Seat;
import com.example.syria_travels.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/seats")
public class SeatController {

    @Autowired
    private SeatService seatService;

    @GetMapping("/by-trip")
    public ResponseEntity<?> getSeatsByTrip(@RequestParam Long routeId) {
        List<Seat> seats = seatService.getSeatsByTour(routeId) ;
        if (seats.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("لا توجد مقاعد لهذه الرحلة");
        }
        return ResponseEntity.ok(seats);
    }
}
