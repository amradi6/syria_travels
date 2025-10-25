package com.example.syria_travels.service;

import com.example.syria_travels.model.User;
import com.example.syria_travels.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String registerUser(User user){
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if(existingUser.isPresent()){
            return "Email already registered!";
        }
        userRepository.save(user);
        return "User registered successfully!";
    }
}
