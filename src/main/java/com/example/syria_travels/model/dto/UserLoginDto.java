package com.example.syria_travels.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserLoginDto {
    @NotBlank(message = "الايميل مطلوب")
    private String email;

    @NotBlank(message = "كلمة السر مطلوبة")
    private String password;
}
