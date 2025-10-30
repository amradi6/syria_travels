package com.example.syria_travels.repository;

import com.example.syria_travels.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByRouteIdAndBookedFalse(Long routeId);

    Optional<Seat> findByRouteIdAndSeatNumber(Long routeId, int seatNumber);

    List<Seat> findByRouteId(Long routeId);
}
