package org.example.application.dto;

import java.time.LocalDate;

public class StudentResponseDTO {
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final LocalDate birthDate;

    public StudentResponseDTO(Long id, String firstName, String lastName, String email, LocalDate birthDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.birthDate = birthDate;
    }

    public Long getId() {
        return id;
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

    @Override
    public String toString() {
        return "Student{id=" + id + ", firstName='" + firstName + "', lastName='" + lastName +
                "', email='" + email + "', birthDate=" + birthDate + "}";
    }
}
