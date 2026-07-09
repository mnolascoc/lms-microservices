package com.tecsup.lms.enrollment.application.usecase;

import org.springframework.stereotype.Component;

import com.tecsup.lms.enrollment.application.event.EnrollmentEventPublisher;
import com.tecsup.lms.enrollment.domain.client.CourseValidationClient;
import com.tecsup.lms.enrollment.domain.client.UserValidationClient;
import com.tecsup.lms.enrollment.domain.exception.InvalidEnrollmentException;
import com.tecsup.lms.enrollment.domain.model.Enrollment;
import com.tecsup.lms.enrollment.domain.model.EnrollmentStatusEnum;
import com.tecsup.lms.enrollment.domain.repository.EnrollmentRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreateEnrollmentUseCase {

    private final EnrollmentRepository enrollmentRepository;
    private final UserValidationClient userValidationClient;
    private final CourseValidationClient courseValidationClient;
    private final EnrollmentEventPublisher enrollmentEventPublisher;

    public Enrollment execute(Enrollment enrollment) {
        log.info("Executing CreateEnrollmentUseCase for user {} and course {}",
                enrollment.getUserId(), enrollment.getCourseId());

        boolean userValid = userValidationClient.validateUser(enrollment.getUserId());
        boolean courseValid = courseValidationClient.validateCourseExists(enrollment.getCourseId());

        if (!userValid) {
            throw new InvalidEnrollmentException("User does not exist or is not active");
        }
        if (!courseValid) {
            throw new InvalidEnrollmentException("Course does not exist");
        }

        enrollment.setStatus(EnrollmentStatusEnum.PENDING_PAYMENT);

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        enrollmentEventPublisher.publishEnrollmentCreated(savedEnrollment);

        return savedEnrollment;
    }
}
