package com.tecsup.lms.enrollment.domain.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {

    private Long id;
    private Long userId;
    private Long courseId;
    private EnrollmentStatusEnum status;
    private LocalDateTime createdAt;

    public void confirm() {
        status = EnrollmentStatusEnum.CONFIRMED;
    }

    public void cancel() {
        status = EnrollmentStatusEnum.CANCELLED;
    }
}
