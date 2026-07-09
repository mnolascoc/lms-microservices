package com.tecsup.lms.notification.infrastructure.messaging.event;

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
public class PaymentApprovedEvent {

    private Long paymentId;
    private Long enrollmentId;
    private Long userId;
    private Long courseId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime occurredAt;
}
