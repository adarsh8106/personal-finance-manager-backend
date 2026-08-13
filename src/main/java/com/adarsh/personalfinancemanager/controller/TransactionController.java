package com.adarsh.personalfinancemanager.controller;

import com.adarsh.personalfinancemanager.dto.ApiResponse;
import com.adarsh.personalfinancemanager.dto.TransactionRequest;
import com.adarsh.personalfinancemanager.dto.TransactionResponse;
import com.adarsh.personalfinancemanager.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ApiResponse addTransaction(@Valid @RequestBody TransactionRequest request,
                                      Authentication authentication) {

        return transactionService.addTransaction(request, authentication);
    }

    @GetMapping
    public List<TransactionResponse> getAllTransactions(Authentication authentication) {

        return transactionService.getAllTransactions(authentication);
    }

    @GetMapping("/search")
    public List<TransactionResponse> searchTransactions(
            Authentication authentication,
            @RequestParam String keyword) {

        return transactionService.searchTransactions(authentication, keyword);
    }

    @GetMapping("/current-month")
    public List<TransactionResponse> getCurrentMonthTransactions(
            Authentication authentication) {

        return transactionService.getCurrentMonthTransactions(authentication);
    }

    @PutMapping("/{id}")
    public TransactionResponse updateTransaction(
            @PathVariable Long id,
            @RequestBody TransactionRequest request,
            Authentication authentication) {

        return transactionService.updateTransaction(id, request, authentication);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(
                transactionService.deleteTransaction(id, authentication)
        );
    }



}