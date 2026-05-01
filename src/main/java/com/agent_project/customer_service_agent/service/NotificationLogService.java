package com.agent_project.customer_service_agent.service;


import com.agent_project.customer_service_agent.Repository.NotificationLogRepository;
import com.agent_project.customer_service_agent.model.NotificationLog;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class NotificationLogService {

    private final NotificationLogRepository notificationRepository;

    public String sendNotification(String message) {

        NotificationLog log = NotificationLog.builder()
                .message(message)
                .sentAt(LocalDateTime.now())
                .build();

        notificationRepository.save(log);

        return "Notification sent: " + message;
    }
}
