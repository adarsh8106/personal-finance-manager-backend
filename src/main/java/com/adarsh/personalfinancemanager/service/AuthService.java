package com.adarsh.personalfinancemanager.service;

import com.adarsh.personalfinancemanager.dto.ApiResponse;
import com.adarsh.personalfinancemanager.dto.AuthResponse;
import com.adarsh.personalfinancemanager.dto.LoginRequest;
import com.adarsh.personalfinancemanager.dto.RegisterRequest;
import com.adarsh.personalfinancemanager.entity.Role;
import com.adarsh.personalfinancemanager.entity.User;
import com.adarsh.personalfinancemanager.exception.EmailAlreadyExistsException;
import com.adarsh.personalfinancemanager.repository.UserRepository;
import com.adarsh.personalfinancemanager.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public ApiResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);

        return new ApiResponse("User registered successfully");
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String token = jwtService.generateToken(request.getEmail());

        return new AuthResponse(token);
    }
}