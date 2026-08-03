package org.example.application.exceptions;

public class EnrollmentNotFoundException extends BusinessException {

    public EnrollmentNotFoundException(Long id) {
        super("Enrollment not found: " + id);
    }
}