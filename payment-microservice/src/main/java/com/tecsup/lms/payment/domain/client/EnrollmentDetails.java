package com.tecsup.lms.payment.domain.client;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentDetails {

    private Long id;
    private Long userId;
    private Long courseId;
    private String status;
}
