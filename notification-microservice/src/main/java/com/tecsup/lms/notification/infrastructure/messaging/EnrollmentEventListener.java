package com.tecsup.lms.notification.infrastructure.messaging;

import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.tecsup.lms.notification.application.service.NotificationApplicationService;
import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.infrastructure.messaging.event.EnrollmentCreatedEvent;
import com.tecsup.lms.notification.infrastructure.messaging.event.EnrollmentUpdatedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
@KafkaListener(topics = "${topics.enrollment-events}", groupId = "${spring.kafka.consumer.group-id}")
public class EnrollmentEventListener {

    private final NotificationApplicationService notificationApplicationService;

    @KafkaHandler
    public void onEnrollmentCreated(EnrollmentCreatedEvent event) {
        log.info("Received EnrollmentCreatedEvent: {}", event);

        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .message(String.format(
                        "Tu matricula (ID: %d) para el curso %d ha sido registrada. Estado: %s.",
                        event.getEnrollmentId(), event.getCourseId(), event.getStatus()))
                .build();

        notificationApplicationService.createNotification(notification);
    }

    @KafkaHandler
    public void onEnrollmentUpdated(EnrollmentUpdatedEvent event) {
        log.info("Received EnrollmentUpdatedEvent: {}", event);

        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .message(String.format(
                        "Tu matricula (ID: %d) para el curso %d ha sido actualizada. Estado: %s.",
                        event.getEnrollmentId(), event.getCourseId(), event.getStatus()))
                .build();

        notificationApplicationService.createNotification(notification);
    }
}
