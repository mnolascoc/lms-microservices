package com.tecsup.lms.enrollment.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.enrollment.application.event.EnrollmentEventPublisher;
import com.tecsup.lms.enrollment.domain.exception.EnrollmentNotFoundException;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class CancelEnrollmentUseCase {

    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentEventPublisher enrollmentEventPublisher;

    public Enrollment execute(Long enrollmentId) {
        log.info("Executing CancelEnrollmentUseCase (SAGA compensation) for enrollment {}", enrollmentId);

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new EnrollmentNotFoundException(enrollmentId));

        enrollment.cancel();
        Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);

        enrollmentEventPublisher.publishEnrollmentUpdated(updatedEnrollment);

        return updatedEnrollment;
    }
}
