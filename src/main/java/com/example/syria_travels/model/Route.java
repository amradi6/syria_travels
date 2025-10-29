package com.example.syria_travels.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "route_id")
    private Long id;

    private String fromCity;

    private String toCity;

    private LocalDate date;

    private LocalDateTime departureTime;

    private int totalSeats;

    private double price;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}
