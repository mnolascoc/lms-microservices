package com.tecsup.lms.enrollment.infrastructure.messaging;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.tecsup.lms.enrollment.application.event.EnrollmentEventPublisher;
import com.tecsup.lms.enrollment.domain.event.EnrollmentCreatedEvent;
import com.tecsup.lms.enrollment.domain.event.EnrollmentUpdatedEvent;
import com.tecsup.lms.enrollment.domain.model.Enrollment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaEnrollmentEventPublisher implements EnrollmentEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${topics.enrollment-events}")
    private String enrollmentEventsTopic;

    @Override
    public void publishEnrollmentCreated(Enrollment enrollment) {
        EnrollmentCreatedEvent event = EnrollmentCreatedEvent.builder()
                .enrollmentId(enrollment.getId())
                .userId(enrollment.getUserId())
                .courseId(enrollment.getCourseId())
                .status(enrollment.getStatus().name())
                .occurredAt(LocalDateTime.now())
                .build();

        log.info("Publishing EnrollmentCreatedEvent to topic {}: {}", enrollmentEventsTopic, event);
        kafkaTemplate.send(enrollmentEventsTopic, String.valueOf(enrollment.getId()), event);
    }

    @Override
    public void publishEnrollmentUpdated(Enrollment enrollment) {
        EnrollmentUpdatedEvent event = EnrollmentUpdatedEvent.builder()
                .enrollmentId(enrollment.getId())
                .userId(enrollment.getUserId())
                .courseId(enrollment.getCourseId())
                .status(enrollment.getStatus().name())
                .occurredAt(LocalDateTime.now())
                .build();

        log.info("Publishing EnrollmentUpdatedEvent to topic {}: {}", enrollmentEventsTopic, event);
        kafkaTemplate.send(enrollmentEventsTopic, String.valueOf(enrollment.getId()), event);
    }
}
