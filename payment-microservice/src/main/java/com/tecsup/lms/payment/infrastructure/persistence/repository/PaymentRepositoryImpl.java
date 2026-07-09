package com.tecsup.lms.payment.infrastructure.persistence.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.domain.repository.PaymentRepository;
import com.tecsup.lms.payment.infrastructure.persistence.mapper.PaymentPersistenceMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class PaymentRepositoryImpl implements PaymentRepository {

    private final JpaPaymentRepository jpaPaymentRepository;
    private final PaymentPersistenceMapper mapper;

    @Override
    public Optional<Payment> findById(Long id) {
        log.debug("Finding payment by id: {}", id);
        return jpaPaymentRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Payment save(Payment payment) {
        log.debug("Saving payment: {}", payment);
        return mapper.toDomain(jpaPaymentRepository.save(mapper.toEntity(payment)));
    }
}
