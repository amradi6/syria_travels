package com.example.syria_travels.service;

import com.example.syria_travels.model.Booking;
import com.example.syria_travels.model.Seat;
import com.example.syria_travels.repository.BookingRepository;
import com.example.syria_travels.repository.RouteRepository;
import com.example.syria_travels.repository.SeatRepository;
import com.example.syria_travels.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private RouteRepository routeRepository;

    @Autowired
    private UserRepository userRepository;

    public String bookSeat(Long userId,Long routeId,int seatNumber){
        Seat seat=seatRepository.findByRouteIdAndSeatNumber(routeId,seatNumber).
                orElseThrow(() -> new IllegalArgumentException("المقعد غير موجود"));
        if(seat.isBooked()){
            return "عذرا هذا المقعد محجوز بالفعل";
        }
        seat.setBooked(true);
        seatRepository.save(seat);

        Booking booking=new Booking();
        booking.setSeat(seat);
        booking.setRoute(routeRepository.findById(routeId).orElseThrow());
        booking.setUser(userRepository.findById(userId).orElseThrow());

        bookingRepository.save(booking);
        return "تم الحجز بنجاح";
    }
}
