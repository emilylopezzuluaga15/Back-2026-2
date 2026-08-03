package org.example.presentation;

import org.example.application.dto.EnrollmentRequestDTO;
import org.example.application.dto.EnrollmentResponseDTO;
import org.example.application.services.EnrollmentService;

import java.util.List;
import java.util.Scanner;

public class EnrollmentMenu {

    private final Scanner scanner;
    private final EnrollmentService enrollmentService;

    public EnrollmentMenu(Scanner scanner, EnrollmentService enrollmentService) {
        this.scanner = scanner;
        this.enrollmentService = enrollmentService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- ENROLLMENTS -----");
            System.out.println("1. Create Enrollment");
            System.out.println("2. Find By Id");
            System.out.println("3. List All");
            System.out.println("4. Cancel Enrollment");
            System.out.println("5. Delete Enrollment");
            System.out.println("0. Back");
            System.out.print("Select an option: ");

            String option = scanner.nextLine().trim();
            try {
                switch (option) {
                    case "1" -> create();
                    case "2" -> findById();
                    case "3" -> listAll();
                    case "4" -> cancel();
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
        System.out.print("Student id: ");
        Long studentId = Long.parseLong(scanner.nextLine().trim());
        System.out.print("Course id: ");
        Long courseId = Long.parseLong(scanner.nextLine().trim());

        EnrollmentResponseDTO created = enrollmentService.create(
                new EnrollmentRequestDTO(studentId, courseId));
        System.out.println("Created: " + created);
    }

    private void findById() {
        System.out.println(enrollmentService.findById(readId()));
    }

    private void listAll() {
        List<EnrollmentResponseDTO> enrollments = enrollmentService.findAll();
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments registered.");
            return;
        }
        enrollments.forEach(System.out::println);
    }

    private void cancel() {
        System.out.println("Cancelled: " + enrollmentService.cancel(readId()));
    }

    private void delete() {
        enrollmentService.delete(readId());
        System.out.println("Enrollment deleted.");
    }

    private Long readId() {
        System.out.print("Id: ");
        return Long.parseLong(scanner.nextLine().trim());
    }
}
