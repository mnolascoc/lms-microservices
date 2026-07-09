package com.tecsup.lms.enrollment.application.event;

import com.tecsup.lms.enrollment.domain.model.Enrollment;

public interface EnrollmentEventPublisher {

    void publishEnrollmentCreated(Enrollment enrollment);

    void publishEnrollmentUpdated(Enrollment enrollment);
}
