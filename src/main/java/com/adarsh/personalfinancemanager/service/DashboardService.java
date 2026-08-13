package com.adarsh.personalfinancemanager.service;

import com.adarsh.personalfinancemanager.dto.DashboardResponse;
import com.adarsh.personalfinancemanager.dto.TransactionResponse;
import com.adarsh.personalfinancemanager.entity.User;
import com.adarsh.personalfinancemanager.exception.ResourceNotFoundException;
import com.adarsh.personalfinancemanager.repository.TransactionRepository;
import com.adarsh.personalfinancemanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public DashboardResponse getDashboard(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        int month = LocalDate.now().getMonthValue();
        int year = LocalDate.now().getYear();

        BigDecimal totalIncome =
                transactionRepository.getMonthlyIncome(user.getId(), month, year);

        BigDecimal totalExpense =
                transactionRepository.getMonthlyExpense(user.getId(), month, year);

        BigDecimal balance = totalIncome.subtract(totalExpense);

        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        long totalTransactions =
                transactionRepository.countByUserAndDateBetween(
                        user,
                        startDate,
                        endDate
                );

        return DashboardResponse.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .balance(balance)
                .totalTransactions(totalTransactions)
                .build();
    }

    public List<TransactionResponse> getRecentTransactions(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return transactionRepository
                .findTop5ByUserOrderByDateDesc(user)
                .stream()
                .map(transaction -> TransactionResponse.builder()
                        .id(transaction.getId())
                        .title(transaction.getTitle())
                        .amount(transaction.getAmount())
                        .type(transaction.getType())
                        .date(transaction.getDate())
                        .note(transaction.getNote())
                        .category(transaction.getCategory().getName())
                        .build())
                .toList();
    }

}