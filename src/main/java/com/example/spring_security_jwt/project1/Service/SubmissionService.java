package com.example.spring_security_jwt.project1.Service;

import com.example.spring_security_jwt.project1.Dto.SubmissionResponseDTO;
import com.example.spring_security_jwt.project1.Repository.AssignmentRepository;
import com.example.spring_security_jwt.project1.Repository.SubmissionRepository;
import com.example.spring_security_jwt.project1.Repository.UserRepository;
import com.example.spring_security_jwt.project1.entity.Assignment;
import com.example.spring_security_jwt.project1.entity.Submission;
import com.example.spring_security_jwt.project1.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private UserRepository userRepository;

    // Student submits assignment
    public Submission submitAssignment(Long assignmentId, String content, Principal principal) {

        String email = principal.getName();

        User student = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (student.getRole() != User.Role.ROLE_STUDENT) {
            throw new RuntimeException("Only students can submit assignments");
        }

        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));


        if (submissionRepository.existsByAssignmentAndStudent(assignment, student)) {
            throw new RuntimeException("You have already submitted this assignment");
        }

        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setContent(content);
        submission.setSubmittedAt(LocalDateTime.now());

        return submissionRepository.save(submission);
    }

    // Teacher views submissions for assignment
    public List<Submission> getSubmissionsByAssignment(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }
    //feedback
    public Submission evaluateSubmission(Long submissionId,
                                         Integer marks,
                                         String feedback,
                                         Principal principal) {

       String email = principal.getName();
        //String email = ((User) principal).getEmail(); // new

        User teacher = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (teacher.getRole() != User.Role.ROLE_TEACHER) {
            throw new RuntimeException("Only teachers can evaluate");
        }

        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        submission.setMarks(marks);
        submission.setFeedback(feedback);

        return submissionRepository.save(submission);
    }
    public List<SubmissionResponseDTO> getSubmissionsByStudent(Principal principal) {
        String email = principal.getName();

        User student = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (student.getRole() != User.Role.ROLE_STUDENT) {
            throw new RuntimeException("Only students can view their submissions");
        }

        List<Submission> submissions = submissionRepository.findByStudentId(student.getId());

        // Convert to DTO
        return submissions.stream().map(sub -> new SubmissionResponseDTO(
                sub.getId(),
                sub.getAssignment().getTitle(),
                sub.getMarks(),
                sub.getFeedback(),
                sub.getSubmittedAt()
        )).toList();
    }
}