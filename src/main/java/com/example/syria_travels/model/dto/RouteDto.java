package com.example.syria_travels.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class RouteDto {
    private String from;
    private String to;
    private LocalDate date;
    private LocalTime departureTime;
    private double price;
    private Long companyId;
}
