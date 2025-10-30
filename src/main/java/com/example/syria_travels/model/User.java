package com.example.syria_travels.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "name is required")
    private String name;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "email is required")
    private String email;

    @Column(nullable = false)
    @NotBlank(message = "password is required")
    private String password;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "phoneNumber is required")
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private Role role;

    private double balance=0.0;
}
