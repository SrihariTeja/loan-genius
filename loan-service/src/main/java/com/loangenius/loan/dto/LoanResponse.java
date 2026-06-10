package com.loangenius.loan.dto;

import com.loangenius.loan.model.LoanStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class LoanResponse {
    private final Long id;
    private final String borrower;
    private final Double amount;
    private final Integer termMonths;
    private final LoanStatus status;
    private final Instant createdAt;
}
