package com.tecsup.lms.payment.domain.repository;

import java.util.Optional;

import com.tecsup.lms.payment.domain.model.Payment;

public interface PaymentRepository {

    Optional<Payment> findById(Long id);

    Payment save(Payment payment);
}
