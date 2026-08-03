package org.example.application.dto;

public class CourseResponseDTO {
    private final Long id;
    private final String code;
    private final String name;
    private final String description;
    private final Integer maxCapacity;

    public CourseResponseDTO(Long id, String code, String name, String description, Integer maxCapacity) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.maxCapacity = maxCapacity;
    }

    public Long getId() {
        return id;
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

    @Override
    public String toString() {
        return "Course{id=" + id + ", code='" + code + "', name='" + name +
                "', description='" + description + "', maxCapacity=" + maxCapacity + "}";
    }
}
