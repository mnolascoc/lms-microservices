package com.tecsup.lms.enrollment.infrastructure.messaging;

import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.tecsup.lms.enrollment.application.service.EnrollmentApplicationService;
import com.tecsup.lms.enrollment.infrastructure.messaging.event.PaymentApprovedEvent;
import com.tecsup.lms.enrollment.infrastructure.messaging.event.PaymentRejectedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Patron SAGA al cancelar o confirmar la inscripción de un estudiante en un
 * curso, dependiendo del resultado del pago.
 */
@Component
@RequiredArgsConstructor
@Slf4j
@KafkaListener(topics = "${topics.payment-events}", groupId = "${spring.kafka.consumer.group-id}")
public class PaymentEventListener {

    private final EnrollmentApplicationService enrollmentApplicationService;

    @KafkaHandler
    public void onPaymentApproved(PaymentApprovedEvent event) {
        log.info("Received PaymentApprovedEvent: {}", event);
        enrollmentApplicationService.confirmEnrollment(event.getEnrollmentId());
    }

    @KafkaHandler
    public void onPaymentRejected(PaymentRejectedEvent event) {
        log.info("Received PaymentRejectedEvent: {}", event);
        enrollmentApplicationService.cancelEnrollment(event.getEnrollmentId());
    }
}
