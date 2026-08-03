package org.example.presentation;

import org.example.application.dto.StudentRequestDTO;
import org.example.application.dto.StudentResponseDTO;
import org.example.application.services.StudentService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class StudentMenu {

    private final Scanner scanner;
    private final StudentService studentService;

    public StudentMenu(Scanner scanner, StudentService studentService) {
        this.scanner = scanner;
        this.studentService = studentService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- STUDENTS -----");
            System.out.println("1. Create");
            System.out.println("2. Find By Id");
            System.out.println("3. List All");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("0. Back");
            System.out.print("Select an option: ");

            String option = scanner.nextLine().trim();
            try {
                switch (option) {
                    case "1" -> create();
                    case "2" -> findById();
                    case "3" -> listAll();
                    case "4" -> update();
                    case "5" -> delete();
                    case "0" -> back = true;
                    default -> System.out.println("Invalid option, try again.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void create() {
        StudentRequestDTO request = readStudentData();
        StudentResponseDTO created = studentService.create(request);
        System.out.println("Created: " + created);
    }

    private void findById() {
        StudentResponseDTO student = studentService.findById(readId());
        System.out.println(student);
    }

    private void listAll() {
        List<StudentResponseDTO> students = studentService.findAll();
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        students.forEach(System.out::println);
    }

    private void update() {
        Long id = readId();
        StudentRequestDTO request = readStudentData();
        System.out.println("Updated: " + studentService.update(id, request));
    }

    private void delete() {
        studentService.delete(readId());
        System.out.println("Student deleted.");
    }

    private StudentRequestDTO readStudentData() {
        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Birth date (yyyy-MM-dd): ");
        LocalDate birthDate = LocalDate.parse(scanner.nextLine().trim());
        return new StudentRequestDTO(firstName, lastName, email, birthDate);
    }

    private Long readId() {
        System.out.print("Id: ");
        return Long.parseLong(scanner.nextLine().trim());
    }
}
