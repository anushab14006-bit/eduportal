package com.example.spring_security_jwt.project1.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubmissionResponseDTO {
    private Long id;
    private String assignmentTitle;
    private Integer marks;
    private String feedback;
    private LocalDateTime submittedAt;
}