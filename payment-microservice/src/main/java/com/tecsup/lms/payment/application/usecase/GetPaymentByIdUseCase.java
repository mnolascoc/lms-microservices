package com.tecsup.lms.payment.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.payment.domain.exception.PaymentNotFoundException;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetPaymentByIdUseCase {

    private final PaymentRepository paymentRepository;

    public Payment execute(Long id) {
        log.debug("Executing GetPaymentByIdUseCase for payment ID: {}", id);

        return paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException(id));
    }
}
