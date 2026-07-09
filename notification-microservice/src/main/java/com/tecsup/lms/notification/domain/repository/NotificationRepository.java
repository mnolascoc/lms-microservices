package com.tecsup.lms.notification.domain.repository;

import java.util.List;

import com.tecsup.lms.notification.domain.model.Notification;

public interface NotificationRepository {

    List<Notification> findByUserId(Long userId);

    Notification save(Notification notification);
}
