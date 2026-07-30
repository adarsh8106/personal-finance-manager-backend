package com.adarsh.personalfinancemanager.controller;

import com.adarsh.personalfinancemanager.dto.CategoryReportResponse;
import com.adarsh.personalfinancemanager.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/expenses-by-category")
    public List<CategoryReportResponse> getExpenseReport(Authentication authentication) {
        return reportService.getExpenseReport(authentication);
    }
}