package com.adarsh.personalfinancemanager.service;

import com.adarsh.personalfinancemanager.dto.CategoryReportResponse;
import com.adarsh.personalfinancemanager.entity.User;
import com.adarsh.personalfinancemanager.exception.ResourceNotFoundException;
import com.adarsh.personalfinancemanager.repository.TransactionRepository;
import com.adarsh.personalfinancemanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public List<CategoryReportResponse> getExpenseReport(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return transactionRepository.getExpenseReportByCategory(user.getId());
    }
}