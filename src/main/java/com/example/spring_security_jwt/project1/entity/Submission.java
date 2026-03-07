package com.example.spring_security_jwt.project1.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@Data
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many submissions can belong to one assignment
    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    // Many submissions belong to one student
    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    private String content;   // for now text submission

    private Integer marks;

    private String feedback;

    private LocalDateTime submittedAt;


    @Column(name = "file_path")
    private String filePath;
}