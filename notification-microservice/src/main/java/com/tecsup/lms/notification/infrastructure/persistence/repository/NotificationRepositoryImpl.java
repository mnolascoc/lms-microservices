package com.tecsup.lms.notification.infrastructure.persistence.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.domain.repository.NotificationRepository;
import com.tecsup.lms.notification.infrastructure.persistence.mapper.NotificationPersistenceMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class NotificationRepositoryImpl implements NotificationRepository {

    private final JpaNotificationRepository jpaNotificationRepository;
    private final NotificationPersistenceMapper mapper;

    @Override
    public List<Notification> findByUserId(Long userId) {
        log.debug("Finding notifications by user id: {}", userId);
        return mapper.toDomainList(jpaNotificationRepository.findByUserId(userId));
    }

    @Override
    public Notification save(Notification notification) {
        log.debug("Saving notification: {}", notification);
        return mapper.toDomain(jpaNotificationRepository.save(mapper.toEntity(notification)));
    }
}
