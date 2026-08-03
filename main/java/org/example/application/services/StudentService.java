package org.example.application.services;

import org.example.application.dto.StudentRequestDTO;
import org.example.application.dto.StudentResponseDTO;
import org.example.application.exceptions.StudentNotFoundException;
import org.example.domain.models.Student;
import org.example.domain.repositories.StudentRepository;
import org.example.shared.ValidationUtils;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class StudentService {

    private final StudentRepository studentRepository;
    private final AtomicLong idCounter = new AtomicLong(1);

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentResponseDTO create(StudentRequestDTO request) {
        ValidationUtils.requireNonBlank(request.getFirstName(), "firstName");
        ValidationUtils.requireNonBlank(request.getLastName(), "lastName");
        ValidationUtils.requireNonBlank(request.getEmail(), "email");
        ValidationUtils.requireNonNull(request.getBirthDate(), "birthDate");

        Student student = new Student(
                idCounter.getAndIncrement(),
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getBirthDate()
        );

        return toResponseDTO(studentRepository.save(student));
    }

    public StudentResponseDTO findById(Long id) {
        return toResponseDTO(getOrThrow(id));
    }

    public List<StudentResponseDTO> findAll() {
        return studentRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public StudentResponseDTO update(Long id, StudentRequestDTO request) {
        Student existing = getOrThrow(id);

        existing.setFirstName(request.getFirstName());
        existing.setLastName(request.getLastName());
        existing.setEmail(request.getEmail());
        existing.setBirthDate(request.getBirthDate());

        return toResponseDTO(studentRepository.update(existing));
    }

    public void delete(Long id) {
        getOrThrow(id);
        studentRepository.deleteById(id);
    }

    private Student getOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    private StudentResponseDTO toResponseDTO(Student student) {
        return new StudentResponseDTO(
                student.getId(), student.getFirstName(), student.getLastName(),
                student.getEmail(), student.getBirthDate());
    }
}
