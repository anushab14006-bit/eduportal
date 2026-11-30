package com.example.spring_security_jwt.project1.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// The unique constraint makes the database itself reject a second submission by the
// same student for the same assignment, even if two requests arrive at the same time.
@Entity
@NoArgsConstructor
@Data
@Table(uniqueConstraints = @UniqueConstraint(
        name = "uk_submission_assignment_student",
        columnNames = {"assignment_id", "student_id"}))
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private Assignment assignment;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private User student;

    @Column(length = 5000)
    private String content;   // text submission

    private Integer marks;

    private String feedback;

    private LocalDateTime submittedAt;

    @Column(name = "file_path")
    private String filePath;
}
