package com.tecsup.lms.enrollment.application.usecase;

import java.util.List;

import org.springframework.stereotype.Component;

import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetEnrollmentsByUserIdUseCase {

    private final EnrollmentRepository enrollmentRepository;

    public List<Enrollment> execute(Long userId) {
        log.debug("Executing GetEnrollmentsByUserIdUseCase for user ID: {}", userId);

        return enrollmentRepository.findByUserId(userId);
    }
}
