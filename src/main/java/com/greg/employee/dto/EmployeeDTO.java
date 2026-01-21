package com.greg.employee.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class EmployeeDTO {
    private String id;
    private String name;
    private String surname;
    private String email;
    private String position;
    private int age;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor with all fields
    public EmployeeDTO(String id, String name, String surname, String email, String position, int age, 
                      LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.position = position;
        this.age = age;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Backward-compatible constructor for tests
    public EmployeeDTO(String id, String name, String surname, String email, String position, int age) {
        this(id, name, surname, email, position, age, null, null);
    }
}
