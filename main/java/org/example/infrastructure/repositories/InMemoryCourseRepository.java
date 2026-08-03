package org.example.infrastructure.repositories;

import org.example.domain.models.Course;
import org.example.domain.repositories.CourseRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryCourseRepository implements CourseRepository {

    private final Map<Long, Course> courses = new HashMap<>();

    @Override
    public Course save(Course course) {
        courses.put(course.getId(), course);
        return course;
    }

    @Override
    public Optional<Course> findById(Long id) {
        return Optional.ofNullable(courses.get(id));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses.values());
    }

    @Override
    public Course update(Course course) {
        courses.put(course.getId(), course);
        return course;
    }

    @Override
    public void deleteById(Long id) {
        courses.remove(id);
    }
}
