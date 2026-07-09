package com.tecsup.lms.notification.infrastructure.messaging;

import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.tecsup.lms.notification.application.service.NotificationApplicationService;
import com.tecsup.lms.notification.domain.model.Notification;
import com.tecsup.lms.notification.infrastructure.messaging.event.PaymentApprovedEvent;
import com.tecsup.lms.notification.infrastructure.messaging.event.PaymentRejectedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
@KafkaListener(topics = "${topics.payment-events}", groupId = "${spring.kafka.consumer.group-id}")
public class PaymentEventListener {

    private final NotificationApplicationService notificationApplicationService;

    @KafkaHandler
    public void onPaymentApproved(PaymentApprovedEvent event) {
        log.info("Received PaymentApprovedEvent: {}", event);

        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .message(String.format(
                        "Tu pago de %s para la matricula (ID: %d) ha sido aprobado.",
                        event.getAmount(), event.getEnrollmentId()))
                .build();

        notificationApplicationService.createNotification(notification);
    }

    @KafkaHandler
    public void onPaymentRejected(PaymentRejectedEvent event) {
        log.info("Received PaymentRejectedEvent: {}", event);

        Notification notification = Notification.builder()
                .userId(event.getUserId())
                .message(String.format(
                        "Tu pago de %s para la matricula (ID: %d) ha sido rechazado.",
                        event.getAmount(), event.getEnrollmentId()))
                .build();

        notificationApplicationService.createNotification(notification);
    }
}
