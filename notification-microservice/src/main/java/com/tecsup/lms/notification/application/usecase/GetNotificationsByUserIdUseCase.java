package com.tecsup.lms.notification.application.usecase;

import java.util.List;

import org.springframework.stereotype.Component;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetNotificationsByUserIdUseCase {

    private final NotificationRepository notificationRepository;

    public List<Notification> execute(Long userId) {
        log.debug("Executing GetNotificationsByUserIdUseCase for user ID: {}", userId);

        return notificationRepository.findByUserId(userId);
    }
}
