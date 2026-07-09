package com.tecsup.lms.payment.infrastructure.persistence.mapper;

import org.mapstruct.Mapper;

import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.infrastructure.persistence.entity.PaymentEntity;

@Mapper(componentModel = "spring")
public interface PaymentPersistenceMapper {

    Payment toDomain(PaymentEntity entity);

    PaymentEntity toEntity(Payment payment);
}
