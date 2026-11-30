package com.example.spring_security_jwt.project1.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AssignmentRequestDTO {

    @NotBlank
    @Size(max = 200)
    private String title;

    @Size(max = 255)
    private String description;

    private LocalDate deadline;
}
