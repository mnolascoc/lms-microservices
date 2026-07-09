package com.tecsup.lms.payment.application.usecase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.tecsup.lms.payment.domain.exception.PaymentNotFoundException;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.model.PaymentStatusEnum;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;

@ExtendWith(MockitoExtension.class)
class GetPaymentByIdUseCaseTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private GetPaymentByIdUseCase getPaymentByIdUseCase;

    @Test
    void shouldReturnPaymentWhenFound() {
        Payment payment = Payment.builder()
                .id(1L)
                .enrollmentId(10L)
                .amount(BigDecimal.valueOf(99.90))
                .status(PaymentStatusEnum.APPROVED)
                .build();
        when(paymentRepository.findById(1L)).thenReturn(Optional.of(payment));

        Payment result = getPaymentByIdUseCase.execute(1L);

        assertEquals(payment, result);
        verify(paymentRepository).findById(1L);
    }

    @Test
    void shouldThrowWhenPaymentDoesNotExist() {
        when(paymentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(PaymentNotFoundException.class, () -> getPaymentByIdUseCase.execute(99L));
        verify(paymentRepository).findById(99L);
    }
}
