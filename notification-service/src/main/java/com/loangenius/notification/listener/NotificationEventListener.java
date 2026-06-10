package com.loangenius.notification.listener;

import com.loangenius.common.constant.CommonConstants;
import com.loangenius.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationEventListener {

    private final NotificationService notificationService;

    @KafkaListener(topics = CommonConstants.KAFKA_LOAN_TOPIC, groupId = "notification-group")
    public void consumeLoanEvent(Map<String, Object> event) {
        log.info("Received loan event for notification: {}", event);
        notificationService.handleNotification(event);
    }
}
