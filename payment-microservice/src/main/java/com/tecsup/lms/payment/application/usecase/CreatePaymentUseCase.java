package com.tecsup.lms.payment.application.usecase;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.stereotype.Component;

import com.tecsup.lms.payment.application.event.PaymentEventPublisher;
import com.tecsup.lms.payment.domain.client.EnrollmentDetails;
import com.tecsup.lms.payment.domain.client.EnrollmentValidationClient;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.model.PaymentStatusEnum;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreatePaymentUseCase {

    private final PaymentRepository paymentRepository;
    private final EnrollmentValidationClient enrollmentValidationClient;
    private final PaymentEventPublisher paymentEventPublisher;
    private final Random random;

    public Payment execute(Payment payment) {
        log.info("Executing CreatePaymentUseCase for enrollment {}", payment.getEnrollmentId());

        EnrollmentDetails enrollmentDetails = enrollmentValidationClient.getEnrollment(payment.getEnrollmentId());

        boolean paid = payment.getAmount().compareTo(BigDecimal.ZERO) > 0 && this.random.nextBoolean();
        payment.setStatus(paid ? PaymentStatusEnum.APPROVED : PaymentStatusEnum.REJECTED);
        payment.setPaidAt(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        if (paid) {
            paymentEventPublisher.publishPaymentApproved(savedPayment, enrollmentDetails);
        } else {
            paymentEventPublisher.publishPaymentRejected(savedPayment, enrollmentDetails);
        }

        return savedPayment;
    }
}
