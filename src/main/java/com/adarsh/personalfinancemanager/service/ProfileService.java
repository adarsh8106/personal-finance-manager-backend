package com.adarsh.personalfinancemanager.service;

import com.adarsh.personalfinancemanager.dto.ProfileResponse;
import com.adarsh.personalfinancemanager.dto.UpdateProfileRequest;
import com.adarsh.personalfinancemanager.entity.User;
import com.adarsh.personalfinancemanager.exception.ResourceNotFoundException;
import com.adarsh.personalfinancemanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserRepository userRepository;

    public ProfileResponse getProfile(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return ProfileResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }

    public ProfileResponse updateProfile(Authentication authentication,
                                         UpdateProfileRequest request) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setFullName(request.getFullName());

        userRepository.save(user);

        return ProfileResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }
}