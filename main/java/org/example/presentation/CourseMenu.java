package org.example.presentation;

import org.example.application.dto.CourseRequestDTO;
import org.example.application.dto.CourseResponseDTO;
import org.example.application.services.CourseService;

import java.util.List;
import java.util.Scanner;

public class CourseMenu {

    private final Scanner scanner;
    private final CourseService courseService;

    public CourseMenu(Scanner scanner, CourseService courseService) {
        this.scanner = scanner;
        this.courseService = courseService;
    }

    public void show() {
        boolean back = false;
        while (!back) {
            System.out.println("\n----- COURSES -----");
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
        CourseRequestDTO request = readCourseData();
        System.out.println("Created: " + courseService.create(request));
    }

    private void findById() {
        System.out.println(courseService.findById(readId()));
    }

    private void listAll() {
        List<CourseResponseDTO> courses = courseService.findAll();
        if (courses.isEmpty()) {
            System.out.println("No courses registered.");
            return;
        }
        courses.forEach(System.out::println);
    }

    private void update() {
        Long id = readId();
        CourseRequestDTO request = readCourseData();
        System.out.println("Updated: " + courseService.update(id, request));
    }

    private void delete() {
        courseService.delete(readId());
        System.out.println("Course deleted.");
    }

    private CourseRequestDTO readCourseData() {
        System.out.print("Code: ");
        String code = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Max capacity: ");
        Integer maxCapacity = Integer.parseInt(scanner.nextLine().trim());
        return new CourseRequestDTO(code, name, description, maxCapacity);
    }

    private Long readId() {
        System.out.print("Id: ");
        return Long.parseLong(scanner.nextLine().trim());
    }
}
