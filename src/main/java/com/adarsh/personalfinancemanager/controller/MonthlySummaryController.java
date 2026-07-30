package com.adarsh.personalfinancemanager.controller;

import com.adarsh.personalfinancemanager.dto.MonthlySummaryResponse;
import com.adarsh.personalfinancemanager.service.MonthlySummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class MonthlySummaryController {

    private final MonthlySummaryService monthlySummaryService;

    @GetMapping("/monthly")
    public MonthlySummaryResponse getMonthlySummary(
            Authentication authentication,
            @RequestParam int month,
            @RequestParam int year) {

        return monthlySummaryService.getMonthlySummary(
                authentication,
                month,
                year
        );
    }
}
