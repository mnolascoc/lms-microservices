package com.tecsup.lms.notification.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tecsup.lms.notification.application.usecase.CreateNotificationUseCase;
import com.tecsup.lms.notification.application.usecase.GetNotificationsByUserIdUseCase;
import com.tecsup.lms.notification.domain.model.Notification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationApplicationService {

    private final CreateNotificationUseCase createNotificationUseCase;
    private final GetNotificationsByUserIdUseCase getNotificationsByUserIdUseCase;

    @Transactional
    public Notification createNotification(Notification notification) {
        return createNotificationUseCase.execute(notification);
    }

    @Transactional(readOnly = true)
    public List<Notification> getNotificationsByUserId(Long userId) {
        return getNotificationsByUserIdUseCase.execute(userId);
    }
}
