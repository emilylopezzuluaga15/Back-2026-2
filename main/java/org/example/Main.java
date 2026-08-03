package org.example;

import org.example.application.services.CourseService;
import org.example.application.services.EnrollmentService;
import org.example.application.services.StudentService;
import org.example.domain.repositories.CourseRepository;
import org.example.domain.repositories.EnrollmentRepository;
import org.example.domain.repositories.StudentRepository;
import org.example.infrastructure.repositories.InMemoryCourseRepository;
import org.example.infrastructure.repositories.InMemoryEnrollmentRepository;
import org.example.infrastructure.repositories.InMemoryStudentRepository;
import org.example.presentation.CourseMenu;
import org.example.presentation.EnrollmentMenu;
import org.example.presentation.MainMenu;
import org.example.presentation.StudentMenu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentRepository studentRepository = new InMemoryStudentRepository();
        CourseRepository courseRepository = new InMemoryCourseRepository();
        EnrollmentRepository enrollmentRepository = new InMemoryEnrollmentRepository();

        StudentService studentService = new StudentService(studentRepository);
        CourseService courseService = new CourseService(courseRepository);
        EnrollmentService enrollmentService = new EnrollmentService(
                enrollmentRepository, studentRepository, courseRepository);

        StudentMenu studentMenu = new StudentMenu(scanner, studentService);
        CourseMenu courseMenu = new CourseMenu(scanner, courseService);
        EnrollmentMenu enrollmentMenu = new EnrollmentMenu(scanner, enrollmentService);

        MainMenu mainMenu = new MainMenu(scanner, studentMenu, courseMenu, enrollmentMenu);
        mainMenu.show();
    }
}
