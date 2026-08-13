package com.adarsh.personalfinancemanager.service;

import com.adarsh.personalfinancemanager.dto.ApiResponse;
import com.adarsh.personalfinancemanager.dto.TransactionRequest;
import com.adarsh.personalfinancemanager.dto.TransactionResponse;
import com.adarsh.personalfinancemanager.entity.Category;
import com.adarsh.personalfinancemanager.entity.Transaction;
import com.adarsh.personalfinancemanager.entity.User;
import com.adarsh.personalfinancemanager.exception.ResourceNotFoundException;
import com.adarsh.personalfinancemanager.repository.CategoryRepository;
import com.adarsh.personalfinancemanager.repository.TransactionRepository;
import com.adarsh.personalfinancemanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ApiResponse addTransaction(TransactionRequest request,
                                      Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Category category = categoryRepository.findByIdAndUser(request.getCategoryId(),user)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Transaction transaction = Transaction.builder()
                .title(request.getTitle())
                .amount(request.getAmount())
                .type(request.getType())
                .date(request.getDate())
                .note(request.getNote())
                .category(category)
                .user(user)
                .build();

        transactionRepository.save(transaction);

        return new ApiResponse("Transaction added successfully");
    }

    public List<TransactionResponse> getAllTransactions(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return transactionRepository.findByUser(user)
                .stream()
                .map(transaction -> new TransactionResponse(
                        transaction.getId(),
                        transaction.getTitle(),
                        transaction.getAmount(),
                        transaction.getType(),
                        transaction.getDate(),
                        transaction.getNote(),
                        transaction.getCategory().getName()
                ))
                .toList();
    }

    public TransactionResponse updateTransaction(Long id,
                                                 TransactionRequest request,
                                                 Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        transaction.setTitle(request.getTitle());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setDate(request.getDate());
        transaction.setNote(request.getNote());
        transaction.setCategory(category);

        transactionRepository.save(transaction);

        return TransactionResponse.builder()
                .id(transaction.getId())
                .title(transaction.getTitle())
                .amount(transaction.getAmount())
                .type(transaction.getType())
                .date(transaction.getDate())
                .note(transaction.getNote())
                .category(transaction.getCategory().getName())
                .build();
    }

    public String deleteTransaction(Long id, Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));

        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("You are not authorized to delete this transaction");
        }

        transactionRepository.delete(transaction);

        return "Transaction deleted successfully";
    }

    public List<TransactionResponse> searchTransactions(
            Authentication authentication,
            String keyword) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return transactionRepository
                .findByUserAndTitleContainingIgnoreCase(user, keyword)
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

    public List<TransactionResponse> getCurrentMonthTransactions(
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        LocalDate now = LocalDate.now();

        return transactionRepository
                .findByUserAndDateBetween(
                        user,
                        now.withDayOfMonth(1),
                        now.withDayOfMonth(now.lengthOfMonth())
                )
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
