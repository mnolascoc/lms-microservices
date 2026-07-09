package com.tecsup.lms.payment.infrastructure.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tecsup.lms.payment.application.service.PaymentApplicationService;
import com.tecsup.lms.payment.domain.model.Payment;
import com.tecsup.lms.payment.infrastructure.web.dto.CreatePaymentRequest;
import com.tecsup.lms.payment.infrastructure.web.dto.PaymentResponse;
import com.tecsup.lms.payment.infrastructure.web.mapper.PaymentDtoMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentApplicationService paymentApplicationService;
    private final PaymentDtoMapper paymentDtoMapper;

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody CreatePaymentRequest request) {
        log.info("REST request to create payment for enrollment {}", request.getEnrollmentId());
        Payment payment = paymentDtoMapper.toDomain(request);
        Payment createdPayment = paymentApplicationService.createPayment(payment);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentDtoMapper.toResponse(createdPayment));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long id) {
        log.info("REST request to get payment by id: {}", id);
        Payment payment = paymentApplicationService.getPaymentById(id);
        return ResponseEntity.ok(paymentDtoMapper.toResponse(payment));
    }
}
