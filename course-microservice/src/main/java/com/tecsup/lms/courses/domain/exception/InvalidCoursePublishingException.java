package com.tecsup.lms.courses.domain.exception;

public class InvalidCoursePublishingException extends RuntimeException {

    public InvalidCoursePublishingException(String message) {
        super(message);
    }

    public InvalidCoursePublishingException(Long id) {
        super("Cannot publish course with id: " + id);
    }
}