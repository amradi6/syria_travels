package com.example.syria_travels.service;

import com.example.syria_travels.model.Seat;
import com.example.syria_travels.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;

    public List<Seat> getAvailableSeats(Long routeId) {
        return seatRepository.findByRouteIdAndBookedFalse(routeId);
    }

    public List<Seat> getSeatsByTour(Long routeId) {
        return seatRepository.findByRouteId(routeId);
    }
}
