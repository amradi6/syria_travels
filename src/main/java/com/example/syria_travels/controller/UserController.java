package com.example.syria_travels.controller;

import com.example.syria_travels.model.dto.UserLoginDto;
import com.example.syria_travels.model.dto.UserSignupDto;
import com.example.syria_travels.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> singUp(@Valid @RequestBody UserSignupDto userSignupDto, BindingResult result) {
        if (result.hasErrors()) {
            List<String> errors;
            errors = result.getAllErrors().
                    stream().
                    map(DefaultMessageSourceResolvable::getDefaultMessage).
                    toList();
            return ResponseEntity.badRequest().body(errors);
        }
        String message = userService.registerUser(userSignupDto);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody UserLoginDto userLoginDto, BindingResult result) {
        if (result.hasErrors()) {
            List<String> errors = result.getAllErrors().
                    stream().
                    map(DefaultMessageSourceResolvable::getDefaultMessage).
                    toList();
            return ResponseEntity.badRequest().body(errors);
        }
        try {
            String message = userService.loginUser(userLoginDto);
            return ResponseEntity.ok(message);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
