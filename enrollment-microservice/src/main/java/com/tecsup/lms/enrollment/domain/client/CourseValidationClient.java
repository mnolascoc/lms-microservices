package com.tecsup.lms.enrollment.domain.client;

public interface CourseValidationClient {

    boolean validateCourseExists(Long courseId);
}
