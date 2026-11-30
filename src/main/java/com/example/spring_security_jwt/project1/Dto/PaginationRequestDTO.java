package com.example.spring_security_jwt.project1.Dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class PaginationRequestDTO {

    @Min(0)
    private int page;

    @Min(1)
    @Max(100)
    private int size;
}
