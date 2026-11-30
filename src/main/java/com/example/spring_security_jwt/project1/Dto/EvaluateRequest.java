package com.example.spring_security_jwt.project1.Dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EvaluateRequest {

    @NotNull
    @Min(0)
    @Max(100)
    private Integer marks;

    @Size(max = 255)
    private String feedback;
}
