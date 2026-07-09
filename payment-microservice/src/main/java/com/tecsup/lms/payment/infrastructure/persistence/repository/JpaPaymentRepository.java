package com.tecsup.lms.payment.infrastructure.persistence.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tecsup.lms.payment.infrastructure.persistence.entity.PaymentEntity;

public interface JpaPaymentRepository extends JpaRepository<PaymentEntity, Long> {

    Optional<PaymentEntity> findById(Long id);

    PaymentEntity save(PaymentEntity paymentEntity);
}
