package com.example.spring_security_jwt.project1.Controller;

import com.example.spring_security_jwt.project1.Dto.LoginRequest;
import com.example.spring_security_jwt.project1.Dto.RegisterRequest;
import com.example.spring_security_jwt.project1.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // -------- Register User --------
    @PostMapping("/register")
    public Map<String, String> register(@RequestBody RegisterRequest request){
        String message = authService.register(request);
        Map<String,String> map = new HashMap<>();
        map.put("message", message);   // return JSON instead of plain string
        return map;
    }

    // -------- Login User --------
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request){
        String token = authService.login(request);  // your existing method
        Map<String,String> map = new HashMap<>();
        map.put("token", token);   // return JSON instead of plain string
        return map;
    }
}