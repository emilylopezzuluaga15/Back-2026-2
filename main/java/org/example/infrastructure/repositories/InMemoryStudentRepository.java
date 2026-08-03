package org.example.infrastructure.repositories;

import org.example.domain.models.Student;
import org.example.domain.repositories.StudentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Long, Student> students = new HashMap<>();

    @Override
    public Student save(Student student) {
        students.put(student.getId(), student);
        return student;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    @Override
    public Student update(Student student) {
        students.put(student.getId(), student);
        return student;
    }

    @Override
    public void deleteById(Long id) {
        students.remove(id);
    }
}
