package com.adarsh.personalfinancemanager.controller;

import com.adarsh.personalfinancemanager.dto.ProfileResponse;
import com.adarsh.personalfinancemanager.dto.UpdateProfileRequest;
import com.adarsh.personalfinancemanager.service.ProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public ProfileResponse getProfile(Authentication authentication) {
        return profileService.getProfile(authentication);
    }

    @PutMapping
    public ProfileResponse updateProfile(
            Authentication authentication,
             @RequestBody UpdateProfileRequest request) {

        return profileService.updateProfile(authentication, request);
    }
}
