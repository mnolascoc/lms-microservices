package com.tecsup.lms.payment.infrastructure.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentClientResponse {

    private Long id;
    private Long userId;
    private Long courseId;
    private String status;
}
