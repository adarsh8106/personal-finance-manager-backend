package com.adarsh.personalfinancemanager.repository;

import com.adarsh.personalfinancemanager.dto.CategoryReportResponse;
import com.adarsh.personalfinancemanager.entity.Transaction;
import com.adarsh.personalfinancemanager.entity.TransactionType;
import com.adarsh.personalfinancemanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUser(User user);

    List<Transaction> findByUserAndTitleContainingIgnoreCase(User user, String keyword);

    List<Transaction> findTop5ByUserOrderByDateDesc(User user);

    List<Transaction> findByUserAndDateBetween(User user, LocalDate start, LocalDate end);

    long countByUserAndDateBetween(User user, LocalDate startDate, LocalDate endDate);


    @Query("""
SELECT COALESCE(SUM(t.amount),0)
FROM Transaction t
WHERE t.user.id=:userId
AND t.type='INCOME'
""")
    BigDecimal getTotalIncome(Long userId);

    @Query("""
SELECT COALESCE(SUM(t.amount),0)
FROM Transaction t
WHERE t.user.id=:userId
AND t.type='EXPENSE'
""")
    BigDecimal getTotalExpense(Long userId);

    long countByUser(User user);

    @Query("""
SELECT new com.adarsh.personalfinancemanager.dto.CategoryReportResponse(
    c.name,
    COALESCE(SUM(t.amount), 0)
)
FROM Transaction t
JOIN t.category c
WHERE t.user.id = :userId
AND t.type = 'EXPENSE'
GROUP BY c.name
ORDER BY SUM(t.amount) DESC
""")
    List<CategoryReportResponse> getExpenseReportByCategory(@Param("userId") Long userId);

    @Query("""
SELECT COALESCE(SUM(t.amount),0)
FROM Transaction t
WHERE t.user.id = :userId
AND t.type = 'INCOME'
AND MONTH(t.date) = :month
AND YEAR(t.date) = :year
""")
    BigDecimal getMonthlyIncome(Long userId, int month, int year);

    @Query("""
SELECT COALESCE(SUM(t.amount),0)
FROM Transaction t
WHERE t.user.id = :userId
AND t.type = 'EXPENSE'
AND MONTH(t.date) = :month
AND YEAR(t.date) = :year
""")
    BigDecimal getMonthlyExpense(Long userId, int month, int year);

}