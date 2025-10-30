package com.example.syria_travels.service;

import com.example.syria_travels.model.Booking;
import com.example.syria_travels.model.Route;
import com.example.syria_travels.model.Seat;
import com.example.syria_travels.model.User;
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

    public String bookSeat(Long userId, Long routeId, int seatNumber,String paymentMethod) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("المستخدم غير موجود"));

        Seat seat = seatRepository.findByRouteIdAndSeatNumber(routeId, seatNumber).
                orElseThrow(() -> new IllegalArgumentException("المقعد غير موجود"));

        Route route = routeRepository.findById(routeId)
                .orElseThrow(() -> new RuntimeException("الرحلة غير موجودة"));

        double price = route.getPrice();
        if (seat.isBooked()) {
            return "عذرا هذا المقعد محجوز بالفعل";
        }
        if (paymentMethod.equalsIgnoreCase("BALANCE")) {
            if (user.getBalance() < price) {
                throw new RuntimeException("الرصيد غير كافٍ لإتمام الحجز");
            }
            user.setBalance(user.getBalance() - price);
            userRepository.save(user);
        } else if (!paymentMethod.equalsIgnoreCase("CASH")) {
            throw new RuntimeException("طريقة الدفع غير صالحة، استخدم BALANCE أو CASH فقط");
        }
        seat.setBooked(true);
        seatRepository.save(seat);

        Booking booking = new Booking();
        booking.setSeat(seat);
        booking.setRoute(routeRepository.findById(routeId).orElseThrow());
        booking.setUser(userRepository.findById(userId).orElseThrow());

        bookingRepository.save(booking);
        return paymentMethod.equalsIgnoreCase("BALANCE")
                ? "تم الحجز بنجاح ، وتم خصم " + price + " من رصيدك. الرصيد المتبقي: " + user.getBalance()
                : "تم الحجز بنجاح ، يرجى القدوم الى الشركة قبل نصف ساعة (كاش).";
    }
}
