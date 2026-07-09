package com.tecsup.lms.notification.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tecsup.lms.notification.infrastructure.persistence.entity.NotificationEntity;

public interface JpaNotificationRepository extends JpaRepository<NotificationEntity, Long> {

    Optional<NotificationEntity> findById(Long id);

    List<NotificationEntity> findByUserId(Long userId);

    NotificationEntity save(NotificationEntity notificationEntity);
}
