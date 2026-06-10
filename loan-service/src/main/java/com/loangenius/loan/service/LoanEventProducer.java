package com.loangenius.loan.service;

import com.loangenius.common.constant.CommonConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoanEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishLoanCreated(Long loanId, String borrower) {
        Map<String, Object> event = new HashMap<>();
        event.put("loanId", loanId);
        event.put("borrower", borrower);
        event.put("eventType", "LOAN_CREATED");
        kafkaTemplate.send(CommonConstants.KAFKA_LOAN_TOPIC, loanId.toString(), event);
        log.info("Published loan created event for loanId={}", loanId);
    }
}
