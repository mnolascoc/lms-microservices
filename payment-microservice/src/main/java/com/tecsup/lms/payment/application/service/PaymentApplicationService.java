package com.tecsup.lms.payment.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tecsup.lms.payment.application.usecase.CreatePaymentUseCase;
import com.tecsup.lms.payment.application.usecase.GetPaymentByIdUseCase;
import com.tecsup.lms.payment.domain.model.Payment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentApplicationService {

    private final CreatePaymentUseCase createPaymentUseCase;
    private final GetPaymentByIdUseCase getPaymentByIdUseCase;

    @Transactional
    public Payment createPayment(Payment payment) {
        return createPaymentUseCase.execute(payment);
    }

    @Transactional(readOnly = true)
    public Payment getPaymentById(Long id) {
        return getPaymentByIdUseCase.execute(id);
    }
}
