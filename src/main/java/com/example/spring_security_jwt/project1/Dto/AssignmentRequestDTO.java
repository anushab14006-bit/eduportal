package com.example.spring_security_jwt.project1.Dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AssignmentRequestDTO {

    private String title;
    private String description;
    private LocalDate deadline;

}
