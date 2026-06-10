package com.loangenius.loan.service;

import com.loangenius.common.exception.ResourceNotFoundException;
import com.loangenius.loan.dto.LoanRequest;
import com.loangenius.loan.dto.LoanResponse;
import com.loangenius.loan.model.LoanApplication;
import com.loangenius.loan.model.LoanStatus;
import com.loangenius.loan.repository.LoanRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository loanRepository;
    private final LoanEventProducer loanEventProducer;

    @Transactional
    public LoanResponse createLoan(LoanRequest request) {
        LoanApplication loan = LoanApplication.builder()
                .borrower(request.getBorrower())
                .amount(request.getAmount())
                .termMonths(request.getTermMonths())
                .status(LoanStatus.PENDING)
                .createdAt(Instant.now())
                .build();
        LoanApplication saved = loanRepository.save(loan);
        loanEventProducer.publishLoanCreated(saved.getId(), saved.getBorrower());
        return mapToResponse(saved);
    }

    @Cacheable(value = "loanApplications", key = "#id")
    @CircuitBreaker(name = "loanServiceCircuitBreaker", fallbackMethod = "fallbackGetLoan")
    public LoanResponse getLoan(Long id) {
        return loanRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Loan application not found."));
    }

    public LoanResponse fallbackGetLoan(Long id, Throwable throwable) {
        return new LoanResponse(id, "unknown", 0.0, 0, LoanStatus.PENDING, Instant.EPOCH);
    }

    private LoanResponse mapToResponse(LoanApplication loan) {
        return new LoanResponse(
                loan.getId(),
                loan.getBorrower(),
                loan.getAmount(),
                loan.getTermMonths(),
                loan.getStatus(),
                loan.getCreatedAt()
        );
    }
}
