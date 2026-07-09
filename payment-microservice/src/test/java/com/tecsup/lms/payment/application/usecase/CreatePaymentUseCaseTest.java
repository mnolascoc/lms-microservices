package com.tecsup.lms.payment.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tecsup.lms.payment.application.event.PaymentEventPublisher;
import com.tecsup.lms.payment.domain.client.EnrollmentDetails;
import com.tecsup.lms.payment.domain.client.EnrollmentValidationClient;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.model.PaymentStatusEnum;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;

@ExtendWith(MockitoExtension.class)
class CreatePaymentUseCaseTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private EnrollmentValidationClient enrollmentValidationClient;

    @Mock
    private PaymentEventPublisher paymentEventPublisher;

    @Mock
    private Random random;

    @InjectMocks
    private CreatePaymentUseCase createPaymentUseCase;

    @Test
    void shouldApproveAndPublishPaymentApprovedEventWhenRandomIsTrue() {
        Payment payment = Payment.builder().enrollmentId(10L).amount(BigDecimal.valueOf(150)).build();
        EnrollmentDetails enrollmentDetails = EnrollmentDetails.builder().id(10L).userId(1L).courseId(2L).build();
        when(enrollmentValidationClient.getEnrollment(10L)).thenReturn(enrollmentDetails);
        when(random.nextBoolean()).thenReturn(true);
        when(paymentRepository.save(any(Payment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Payment result = createPaymentUseCase.execute(payment);

        assertEquals(PaymentStatusEnum.APPROVED, result.getStatus());
        verify(paymentEventPublisher).publishPaymentApproved(result, enrollmentDetails);
    }

    @Test
    void shouldRejectAndPublishPaymentRejectedEventWhenRandomIsFalse() {
        Payment payment = Payment.builder().enrollmentId(10L).amount(BigDecimal.valueOf(150)).build();
        EnrollmentDetails enrollmentDetails = EnrollmentDetails.builder().id(10L).userId(1L).courseId(2L).build();
        when(enrollmentValidationClient.getEnrollment(10L)).thenReturn(enrollmentDetails);
        when(random.nextBoolean()).thenReturn(false);
        when(paymentRepository.save(any(Payment.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Payment result = createPaymentUseCase.execute(payment);

        assertEquals(PaymentStatusEnum.REJECTED, result.getStatus());
        verify(paymentEventPublisher).publishPaymentRejected(result, enrollmentDetails);
    }
}
