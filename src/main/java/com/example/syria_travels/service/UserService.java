package com.example.syria_travels.service;

import com.example.syria_travels.model.User;
import com.example.syria_travels.model.dto.UserLoginDto;
import com.example.syria_travels.model.dto.UserSignupDto;
import com.example.syria_travels.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String registerUser(UserSignupDto userSignupDto) {
        if (userSignupDto.getEmail() == null || userSignupDto.getEmail().isBlank()) {
            throw new IllegalArgumentException("البريد الالكتروني مطلوب");
        }
        if (userSignupDto.getName() == null || userSignupDto.getName().isBlank()) {
            throw new IllegalArgumentException("الاسم مطلوب");
        }
        if (userSignupDto.getPhoneNumber() == null || userSignupDto.getPhoneNumber().isBlank()) {
            throw new IllegalArgumentException("رقم الهاتف مطلوب");
        }
        if (userSignupDto.getPassword() == null || userSignupDto.getPassword().isBlank()) {
            throw new IllegalArgumentException("كلمة السر مطلوبة");
        }
        User user = new User();
        user.setName(userSignupDto.getName());
        user.setEmail(userSignupDto.getEmail());
        user.setPassword(userSignupDto.getPassword());
        user.setPhoneNumber(userSignupDto.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(userSignupDto.getPassword()));
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            return "الايميل موجود من قيل";
        }
        userRepository.save(user);
        return "تم إنشاء الحساب بنجاح";
    }

    public String loginUser(UserLoginDto userLoginDto) {
        Optional<User> userOpt = userRepository.findByEmail(userLoginDto.getEmail());
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("المستخدم غير موجود الرجاء عمل حساب");
        }
        User user = userOpt.get();
        if (!passwordEncoder.matches(userLoginDto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("كلمة المرور غير صحيحة");
        }
        return "تم تسجيل الدخول بنجاح";
    }
}
