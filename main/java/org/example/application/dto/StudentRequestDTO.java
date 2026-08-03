package org.example.application.dto;

import java.time.LocalDate;

public class StudentRequestDTO {
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate birthDate;

    public StudentRequestDTO() {
    }

    public StudentRequestDTO(String firstName, String lastName, String email, LocalDate birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.birthDate = birthDate;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }
}
