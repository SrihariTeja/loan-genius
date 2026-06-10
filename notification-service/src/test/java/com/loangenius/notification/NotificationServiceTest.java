package com.loangenius.notification;

import com.loangenius.notification.service.NotificationService;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class NotificationServiceTest {

    private final NotificationService notificationService = new NotificationService();

    @Test
    void shouldStoreIncomingEvents() {
        Map<String, Object> event = Map.of("loanId", 1L, "eventType", "LOAN_CREATED");
        notificationService.handleNotification(event);

        assertThat(notificationService.listNotifications()).hasSize(1);
        assertThat(notificationService.listNotifications().get(0).get("eventType")).isEqualTo("LOAN_CREATED");
    }
}
