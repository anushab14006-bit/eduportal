package com.example.spring_security_jwt.project1.Dto;


import lombok.Data;

@Data
public class EvaluateRequest {

    private Integer marks;
    private String feedback;

}