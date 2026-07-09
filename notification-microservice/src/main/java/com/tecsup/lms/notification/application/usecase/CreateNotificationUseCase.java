package com.tecsup.lms.notification.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;
import com.tecsup.lms.notification.domain.service.NotificationSender;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreateNotificationUseCase {

    private final NotificationRepository notificationRepository;
    private final NotificationSender notificationSender;

    public Notification execute(Notification notification) {
        log.info("Executing CreateNotificationUseCase for user {}", notification.getUserId());
        log.info("Sending notification to user {} with message: {}", notification.getUserId(),
                notification.getMessage());

        notification.setSent(false);
        Notification savedNotification = notificationRepository.save(notification);

        notificationSender.send(savedNotification);
        savedNotification.markAsSent();

        return notificationRepository.save(savedNotification);
    }
}
