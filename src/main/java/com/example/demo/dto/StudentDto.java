package com.example.demo.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data       //  creates getters, setters, toString, equals, and hashCode methods
@AllArgsConstructor // creates a constructor with all fields as parameters

public class StudentDto {
    private long id;
    private String name;
    private String email;
}
