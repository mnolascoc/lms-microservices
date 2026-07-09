package com.tecsup.lms.payment.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    private Long id;
    private Long enrollmentId;
    private BigDecimal amount;
    private PaymentStatusEnum status;
    private LocalDateTime paidAt;
}
