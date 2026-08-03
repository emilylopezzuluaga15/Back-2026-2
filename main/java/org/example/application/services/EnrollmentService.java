package org.example.application.services;

import org.example.application.exceptions.BusinessException;
import org.example.application.dto.EnrollmentRequestDTO;
import org.example.application.dto.EnrollmentResponseDTO;
import org.example.application.exceptions.CourseNotFoundException;
import org.example.application.exceptions.EnrollmentNotFoundException;
import org.example.application.exceptions.StudentNotFoundException;
import org.example.domain.models.Course;
import org.example.domain.models.Enrollment;
import org.example.domain.models.EnrollmentStatus;
import org.example.domain.repositories.CourseRepository;
import org.example.domain.repositories.EnrollmentRepository;
import org.example.domain.repositories.StudentRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final AtomicLong idCounter = new AtomicLong(1);

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                              StudentRepository studentRepository,
                              CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public EnrollmentResponseDTO create(EnrollmentRequestDTO request) {
        studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new StudentNotFoundException(request.getStudentId()));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new CourseNotFoundException(request.getCourseId()));

        long activeCount = enrollmentRepository.findByCourseId(course.getId()).stream()
                .filter(e -> e.getStatus() == EnrollmentStatus.ACTIVE)
                .count();

        if (activeCount >= course.getMaxCapacity()) {
            throw new BusinessException("Course has reached its maximum capacity: " + course.getId());
        }

        Enrollment enrollment = new Enrollment(
                idCounter.getAndIncrement(),
                request.getStudentId(),
                request.getCourseId(),
                LocalDate.now(),
                EnrollmentStatus.ACTIVE
        );

        return toResponseDTO(enrollmentRepository.save(enrollment));
    }

    public EnrollmentResponseDTO findById(Long id) {
        return toResponseDTO(getOrThrow(id));
    }

    public List<EnrollmentResponseDTO> findAll() {
        return enrollmentRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public EnrollmentResponseDTO cancel(Long id) {
        Enrollment enrollment = getOrThrow(id);
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        return toResponseDTO(enrollmentRepository.update(enrollment));
    }

    public void delete(Long id) {
        getOrThrow(id);
        enrollmentRepository.deleteById(id);
    }

    private Enrollment getOrThrow(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new EnrollmentNotFoundException(id));
    }

    private EnrollmentResponseDTO toResponseDTO(Enrollment enrollment) {
        return new EnrollmentResponseDTO(
                enrollment.getId(), enrollment.getStudentId(), enrollment.getCourseId(),
                enrollment.getEnrollmentDate(), enrollment.getStatus());
    }
}
