package com.tecsup.lms.payment.infrastructure.messaging;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.tecsup.lms.payment.application.event.PaymentEventPublisher;
import com.tecsup.lms.payment.domain.client.EnrollmentDetails;
import com.tecsup.lms.payment.domain.event.PaymentApprovedEvent;
import com.tecsup.lms.payment.domain.event.PaymentRejectedEvent;
import com.tecsup.lms.payment.domain.model.Payment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class KafkaPaymentEventPublisher implements PaymentEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${topics.payment-events}")
    private String paymentEventsTopic;

    @Override
    public void publishPaymentApproved(Payment payment, EnrollmentDetails enrollmentDetails) {
        PaymentApprovedEvent event = PaymentApprovedEvent.builder()
                .paymentId(payment.getId())
                .enrollmentId(payment.getEnrollmentId())
                .userId(enrollmentDetails.getUserId())
                .courseId(enrollmentDetails.getCourseId())
                .amount(payment.getAmount())
                .status(payment.getStatus().name())
                .occurredAt(LocalDateTime.now())
                .build();

        log.info("Publishing PaymentApprovedEvent to topic {}: {}", paymentEventsTopic, event);
        kafkaTemplate.send(paymentEventsTopic, String.valueOf(payment.getEnrollmentId()), event);
    }

    @Override
    public void publishPaymentRejected(Payment payment, EnrollmentDetails enrollmentDetails) {
        PaymentRejectedEvent event = PaymentRejectedEvent.builder()
                .paymentId(payment.getId())
                .enrollmentId(payment.getEnrollmentId())
                .userId(enrollmentDetails.getUserId())
                .courseId(enrollmentDetails.getCourseId())
                .amount(payment.getAmount())
                .status(payment.getStatus().name())
                .occurredAt(LocalDateTime.now())
                .build();

        log.info("Publishing PaymentRejectedEvent to topic {}: {}", paymentEventsTopic, event);
        kafkaTemplate.send(paymentEventsTopic, String.valueOf(payment.getEnrollmentId()), event);
    }
}
