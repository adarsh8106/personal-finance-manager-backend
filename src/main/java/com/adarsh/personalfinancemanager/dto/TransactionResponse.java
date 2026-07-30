package com.adarsh.personalfinancemanager.dto;

import com.adarsh.personalfinancemanager.entity.TransactionType;
import jdk.jshell.Snippet;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {

    private long id;
    private String title;
    private BigDecimal amount;
    private TransactionType type;
    private LocalDate date;
    private String note;
    private String category;

}
