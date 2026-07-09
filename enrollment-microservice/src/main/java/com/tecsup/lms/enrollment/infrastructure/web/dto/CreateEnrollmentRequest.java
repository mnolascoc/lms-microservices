package com.tecsup.lms.enrollment.infrastructure.web.dto;

import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateEnrollmentRequest {

    @NotNull(message = "User id is required")
    private Long userId;

    @NotNull(message = "Course id is required")
    private Long courseId;
}
