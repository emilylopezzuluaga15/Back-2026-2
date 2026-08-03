package org.example.application.dto;

public class CourseRequestDTO {
    private String code;
    private String name;
    private String description;
    private Integer maxCapacity;

    public CourseRequestDTO() {
    }

    public CourseRequestDTO(String code, String name, String description, Integer maxCapacity) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.maxCapacity = maxCapacity;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Integer getMaxCapacity() {
        return maxCapacity;
    }
}
