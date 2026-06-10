package com.loangenius.loan;

import com.loangenius.loan.dto.LoanRequest;
import com.loangenius.loan.model.LoanApplication;
import com.loangenius.loan.model.LoanStatus;
import com.loangenius.loan.repository.LoanRepository;
import com.loangenius.loan.service.LoanEventProducer;
import com.loangenius.loan.service.LoanService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LoanServiceTest {

    private LoanService loanService;

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private LoanEventProducer loanEventProducer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        loanService = new LoanService(loanRepository, loanEventProducer);
    }

    @Test
    void shouldCreateLoanAndPublishEvent() {
        LoanRequest request = new LoanRequest();
        request.setBorrower("Test Borrower");
        request.setAmount(25000.0);
        request.setTermMonths(36);

        LoanApplication saved = LoanApplication.builder()
                .id(1L)
                .borrower(request.getBorrower())
                .amount(request.getAmount())
                .termMonths(request.getTermMonths())
                .status(LoanStatus.PENDING)
                .createdAt(Instant.now())
                .build();
        when(loanRepository.save(org.mockito.ArgumentMatchers.any(LoanApplication.class))).thenReturn(saved);

        var response = loanService.createLoan(request);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getStatus()).isEqualTo(LoanStatus.PENDING);
        ArgumentCaptor<Long> idCaptor = ArgumentCaptor.forClass(Long.class);
        verify(loanEventProducer).publishLoanCreated(idCaptor.capture(), org.mockito.ArgumentMatchers.eq(request.getBorrower()));
        assertThat(idCaptor.getValue()).isEqualTo(1L);
    }
}
