package com.example.spring_security_jwt.project1.Dto;

import lombok.Data;
import jakarta.validation.constraints.Min;

@Data
public class PaginationRequestDTO {

    @Min(0)
    private int page;

    @Min(1)
    private int size;
}
