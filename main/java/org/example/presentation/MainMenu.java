package org.example.presentation;

import java.util.Scanner;

public class MainMenu {

    private final Scanner scanner;
    private final StudentMenu studentMenu;
    private final CourseMenu courseMenu;
    private final EnrollmentMenu enrollmentMenu;

    public MainMenu(Scanner scanner, StudentMenu studentMenu, CourseMenu courseMenu, EnrollmentMenu enrollmentMenu) {
        this.scanner = scanner;
        this.studentMenu = studentMenu;
        this.courseMenu = courseMenu;
        this.enrollmentMenu = enrollmentMenu;
    }

    public void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Students");
            System.out.println("2. Courses");
            System.out.println("3. Enrollments");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> studentMenu.show();
                case "2" -> courseMenu.show();
                case "3" -> enrollmentMenu.show();
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }
}
