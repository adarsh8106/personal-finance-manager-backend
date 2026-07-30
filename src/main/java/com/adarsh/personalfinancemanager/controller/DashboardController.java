package com.adarsh.personalfinancemanager.controller;

import com.adarsh.personalfinancemanager.dto.DashboardResponse;
import com.adarsh.personalfinancemanager.dto.TransactionResponse;
import com.adarsh.personalfinancemanager.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public DashboardResponse getDashboard(Authentication authentication) {
        return dashboardService.getDashboard(authentication);
    }

    @GetMapping("/recent-transactions")
    public List<TransactionResponse> getRecentTransactions(Authentication authentication) {
        return dashboardService.getRecentTransactions(authentication);
    }

}