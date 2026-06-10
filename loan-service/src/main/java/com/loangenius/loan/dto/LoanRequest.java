package com.loangenius.loan.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LoanRequest {
    @NotBlank
    private String borrower;

    @NotNull
    @Min(1000)
    private Double amount;

    @NotNull
    @Min(6)
    private Integer termMonths;
}
