package com.example.syria_travels.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequestDto {
    private Long userId;

    private Long tripId;

    private int seatNumber;

    private String paymentMethod;
}
