package com.tecsup.lms.enrollment.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tecsup.lms.enrollment.application.usecase.CancelEnrollmentUseCase;
import com.tecsup.lms.enrollment.application.usecase.ConfirmEnrollmentUseCase;
import com.tecsup.lms.enrollment.application.usecase.CreateEnrollmentUseCase;
import com.tecsup.lms.enrollment.application.usecase.GetEnrollmentByIdUseCase;
import com.tecsup.lms.enrollment.application.usecase.GetEnrollmentsByUserIdUseCase;
import com.tecsup.lms.enrollment.domain.model.Enrollment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EnrollmentApplicationService {

    private final CreateEnrollmentUseCase createEnrollmentUseCase;
    private final GetEnrollmentByIdUseCase getEnrollmentByIdUseCase;
    private final GetEnrollmentsByUserIdUseCase getEnrollmentsByUserIdUseCase;
    private final ConfirmEnrollmentUseCase confirmEnrollmentUseCase;
    private final CancelEnrollmentUseCase cancelEnrollmentUseCase;

    @Transactional
    public Enrollment createEnrollment(Enrollment enrollment) {
        return createEnrollmentUseCase.execute(enrollment);
    }

    @Transactional
    public Enrollment confirmEnrollment(Long enrollmentId) {
        return confirmEnrollmentUseCase.execute(enrollmentId);
    }

    @Transactional
    public Enrollment cancelEnrollment(Long enrollmentId) {
        return cancelEnrollmentUseCase.execute(enrollmentId);
    }

    @Transactional(readOnly = true)
    public Enrollment getEnrollmentById(Long id) {
        return getEnrollmentByIdUseCase.execute(id);
    }

    @Transactional(readOnly = true)
    public List<Enrollment> getEnrollmentsByUserId(Long userId) {
        return getEnrollmentsByUserIdUseCase.execute(userId);
    }
}
