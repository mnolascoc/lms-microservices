package com.tecsup.lms.enrollment.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.enrollment.domain.exception.EnrollmentNotFoundException;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetEnrollmentByIdUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public Enrollment execute(Long id) {
        log.debug("Executing GetEnrollmentByIdUseCase for enrollment ID: {}", id);

        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
    }
}
