package com.example.syria_travels.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromCity;

    private String toCity;

    private LocalDateTime departureTime;

    private double price;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}
