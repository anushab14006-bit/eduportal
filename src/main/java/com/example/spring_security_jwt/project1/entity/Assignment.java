package com.example.spring_security_jwt.project1.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@Data
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private LocalDate deadline;
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private User teacher;
}

    // getters and setters

