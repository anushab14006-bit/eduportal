package com.example.spring_security_jwt.project1.Controller;

import com.example.spring_security_jwt.project1.Dto.EvaluateRequest;
import com.example.spring_security_jwt.project1.Dto.SubmissionResponseDTO;
import com.example.spring_security_jwt.project1.Service.SubmissionService;
import com.example.spring_security_jwt.project1.entity.Submission;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    // Student submits a text answer
    @PostMapping("/{assignmentId}")
    @PreAuthorize("hasRole('STUDENT')")
    public Submission submitAssignment(@PathVariable Long assignmentId,
                                       @RequestBody String content,
                                       Principal principal) {
        return submissionService.submitAssignment(assignmentId, content, principal.getName());
    }

    // Student submits a PDF
    @PostMapping("/submit")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<String> submitPdf(@RequestParam("assignmentId") Long assignmentId,
                                            @RequestParam("file") MultipartFile file,
                                            Principal principal) {
        submissionService.submitPdf(assignmentId, file, principal.getName());
        return ResponseEntity.ok("Submission successful");
    }

    // Teacher views submissions of their own assignment
    @GetMapping("/assignment/{assignmentId}")
    @PreAuthorize("hasRole('TEACHER')")
    public List<Submission> getSubmissions(@PathVariable Long assignmentId, Principal principal) {
        return submissionService.getSubmissionsByAssignment(assignmentId, principal.getName());
    }

    // Teacher grades a submission of their own assignment
    @PutMapping("/{submissionId}/evaluate")
    @PreAuthorize("hasRole('TEACHER')")
    public Submission evaluateSubmission(@PathVariable Long submissionId,
                                         @Valid @RequestBody EvaluateRequest request,
                                         Principal principal) {
        return submissionService.evaluateSubmission(
                submissionId, request.getMarks(), request.getFeedback(), principal.getName());
    }

    // Student views their own submissions
    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public List<SubmissionResponseDTO> getMySubmissions(Principal principal) {
        return submissionService.getSubmissionsByStudent(principal.getName());
    }
}
