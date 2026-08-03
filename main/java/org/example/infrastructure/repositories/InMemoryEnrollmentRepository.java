package org.example.infrastructure.repositories;

import org.example.domain.models.Enrollment;
import org.example.domain.repositories.EnrollmentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class InMemoryEnrollmentRepository implements EnrollmentRepository {

    private final Map<Long, Enrollment> enrollments = new HashMap<>();

    @Override
    public Enrollment save(Enrollment enrollment) {
        enrollments.put(enrollment.getId(), enrollment);
        return enrollment;
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return Optional.ofNullable(enrollments.get(id));
    }

    @Override
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments.values());
    }

    @Override
    public List<Enrollment> findByCourseId(Long courseId) {
        return enrollments.values().stream()
                .filter(e -> e.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }

    @Override
    public Enrollment update(Enrollment enrollment) {
        enrollments.put(enrollment.getId(), enrollment);
        return enrollment;
    }

    @Override
    public void deleteById(Long id) {
        enrollments.remove(id);
    }
}
