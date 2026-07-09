package com.tecsup.lms.payment.infrastructure.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.infrastructure.web.dto.CreatePaymentRequest;
import com.tecsup.lms.payment.infrastructure.web.dto.PaymentResponse;

@Mapper(componentModel = "spring")
public interface PaymentDtoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "paidAt", ignore = true)
    Payment toDomain(CreatePaymentRequest request);

    PaymentResponse toResponse(Payment payment);
}
