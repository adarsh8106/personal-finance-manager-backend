package com.adarsh.personalfinancemanager.controller;

import com.adarsh.personalfinancemanager.dto.ApiResponse;
import com.adarsh.personalfinancemanager.dto.AuthResponse;
import com.adarsh.personalfinancemanager.dto.LoginRequest;
import com.adarsh.personalfinancemanager.dto.RegisterRequest;
import com.adarsh.personalfinancemanager.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

//    @PostMapping("/login")
//    public String test() {
//        return "LOGIN API WORKING";
//    }

}