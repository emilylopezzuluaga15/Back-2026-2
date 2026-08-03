package org.example.application.dto;

import org.example.domain.models.EnrollmentStatus;

import java.time.LocalDate;

public class EnrollmentResponseDTO {
    private final Long id;
    private final Long studentId;
    private final Long courseId;
    private final LocalDate enrollmentDate;
    private final EnrollmentStatus status;

    public EnrollmentResponseDTO(Long id, Long studentId, Long courseId, LocalDate enrollmentDate, EnrollmentStatus status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Enrollment{id=" + id + ", studentId=" + studentId + ", courseId=" + courseId +
                ", enrollmentDate=" + enrollmentDate + ", status=" + status + "}";
    }
}
