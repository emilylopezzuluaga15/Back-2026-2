package org.example.application.services;

import org.example.application.dto.CourseRequestDTO;
import org.example.application.dto.CourseResponseDTO;
import org.example.application.exceptions.CourseNotFoundException;
import org.example.domain.models.Course;
import org.example.domain.repositories.CourseRepository;
import org.example.shared.ValidationUtils;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class CourseService {

    private final CourseRepository courseRepository;
    private final AtomicLong idCounter = new AtomicLong(1);

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseResponseDTO create(CourseRequestDTO request) {
        ValidationUtils.requireNonBlank(request.getCode(), "code");
        ValidationUtils.requireNonBlank(request.getName(), "name");
        ValidationUtils.requirePositive(request.getMaxCapacity(), "maxCapacity");

        Course course = new Course(
                idCounter.getAndIncrement(),
                request.getCode(),
                request.getName(),
                request.getDescription(),
                request.getMaxCapacity()
        );

        return toResponseDTO(courseRepository.save(course));
    }

    public CourseResponseDTO findById(Long id) {
        return toResponseDTO(getOrThrow(id));
    }

    public List<CourseResponseDTO> findAll() {
        return courseRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public CourseResponseDTO update(Long id, CourseRequestDTO request) {
        Course existing = getOrThrow(id);

        existing.setCode(request.getCode());
        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setMaxCapacity(request.getMaxCapacity());

        return toResponseDTO(courseRepository.update(existing));
    }

    public void delete(Long id) {
        getOrThrow(id);
        courseRepository.deleteById(id);
    }

    private Course getOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));
    }

    private CourseResponseDTO toResponseDTO(Course course) {
        return new CourseResponseDTO(
                course.getId(), course.getCode(), course.getName(),
                course.getDescription(), course.getMaxCapacity());
    }
}
