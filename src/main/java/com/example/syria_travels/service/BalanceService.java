package com.example.syria_travels.service;

import com.example.syria_travels.model.User;
import com.example.syria_travels.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BalanceService {

    private final UserRepository userRepository;

    public void addBalance(Long userId, double amount) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("المستخدم غير موجود"));
        user.setBalance(amount);
        userRepository.save(user);
    }

    public void deductBalance(Long userId, double amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("المستخدم غير موجود"));

        if (user.getBalance() < amount) {
            throw new RuntimeException("الرصيد غير كافٍ");
        }

        user.setBalance(user.getBalance() - amount);
        userRepository.save(user);
    }

    public double getUserBalance(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("المستخدم غير موجود"));
        return user.getBalance();
    }
}
