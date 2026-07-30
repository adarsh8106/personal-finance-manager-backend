package com.adarsh.personalfinancemanager.service;

import com.adarsh.personalfinancemanager.dto.MonthlySummaryResponse;
import com.adarsh.personalfinancemanager.entity.User;
import com.adarsh.personalfinancemanager.exception.ResourceNotFoundException;
import com.adarsh.personalfinancemanager.repository.TransactionRepository;
import com.adarsh.personalfinancemanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class MonthlySummaryService {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public MonthlySummaryResponse getMonthlySummary(
            Authentication authentication,
            int month,
            int year) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        BigDecimal income =
                transactionRepository.getMonthlyIncome(user.getId(), month, year);

        BigDecimal expense =
                transactionRepository.getMonthlyExpense(user.getId(), month, year);

        BigDecimal balance = income.subtract(expense);

        return MonthlySummaryResponse.builder()
                .income(income)
                .expense(expense)
                .balance(balance)
                .build();
    }
}