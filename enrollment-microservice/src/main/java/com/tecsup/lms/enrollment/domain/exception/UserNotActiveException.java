package com.tecsup.lms.enrollment.domain.exception;

public class UserNotActiveException extends RuntimeException {

    public UserNotActiveException(String message) {
        super(message);
    }

    public UserNotActiveException(Long id) {
        super("User is not active with id: " + id);
    }
}
