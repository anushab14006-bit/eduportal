package com.example.spring_security_jwt.project1.Dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;

}
