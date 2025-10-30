package com.example.syria_travels.controller;

import com.example.syria_travels.model.dto.BalanceDto;
import com.example.syria_travels.service.BalanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/balance")
@RequiredArgsConstructor
public class BalanceController {

    private final BalanceService balanceService;

    @PostMapping("/add")
    public ResponseEntity<?> addBalance(@RequestBody BalanceDto balanceDto){
        try{
            balanceService.addBalance(balanceDto.getUserId(), balanceDto.getAmount());
            return ResponseEntity.ok("تم إضافة الرصيد بنجاح");
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/deduct")
    public ResponseEntity<?> deductBalance(@RequestBody BalanceDto dto) {
        try {
            balanceService.deductBalance(dto.getUserId(), dto.getAmount());
            return ResponseEntity.ok("تم خصم الرصيد بنجاح");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getBalance(@PathVariable Long userId) {
        try {
            double balance = balanceService.getUserBalance(userId);
            return ResponseEntity.ok(balance);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
