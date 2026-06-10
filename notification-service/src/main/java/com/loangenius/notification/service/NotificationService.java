package com.loangenius.notification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class NotificationService {

    private final List<Map<String, Object>> events = Collections.synchronizedList(new ArrayList<>());

    public void handleNotification(Map<String, Object> event) {
        log.info("Processing notification event: {}", event);
        events.add(event);
    }

    public List<Map<String, Object>> listNotifications() {
        return List.copyOf(events);
    }
}
