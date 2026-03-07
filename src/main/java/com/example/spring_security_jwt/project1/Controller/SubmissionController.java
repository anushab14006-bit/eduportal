package com.example.spring_security_jwt.project1.Controller;


import com.example.spring_security_jwt.project1.Dto.EvaluateRequest;
import com.example.spring_security_jwt.project1.Dto.SubmissionResponseDTO;
import com.example.spring_security_jwt.project1.Repository.SubmissionRepository;
import com.example.spring_security_jwt.project1.Repository.UserRepository;
import com.example.spring_security_jwt.project1.Service.SubmissionService;
import com.example.spring_security_jwt.project1.entity.Submission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.spring_security_jwt.project1.Repository.AssignmentRepository;
import com.example.spring_security_jwt.project1.entity.Assignment;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private UserRepository userRepository;

    // Student submits
    @PostMapping("/{assignmentId}")
    //@PreAuthorize("hasRole('STUDENT')")
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    public Submission submitAssignment(
            @PathVariable Long assignmentId,
            @RequestBody String content,
            Principal principal) {

        return submissionService.submitAssignment(assignmentId, content, principal);
    }

    // Teacher views submissions
    @GetMapping("/assignment/{assignmentId}")
    //@PreAuthorize("hasRole('TEACHER')")
   @PreAuthorize("hasAuthority('ROLE_TEACHER')")
    public List<Submission> getSubmissions(@PathVariable Long assignmentId) {
        return submissionService.getSubmissionsByAssignment(assignmentId);
    }
    @PutMapping("/{submissionId}/evaluate")
    @PreAuthorize("hasAuthority('ROLE_TEACHER')")
    public Submission evaluateSubmission(
            @PathVariable Long submissionId,
            @RequestBody EvaluateRequest request,
            Principal principal) {

        return submissionService.evaluateSubmission(
                submissionId,
                request.getMarks(),
                request.getFeedback(),
                principal
        );
    }
    // Student views their own submissions
    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public List<SubmissionResponseDTO> getMySubmissions(Principal principal) {
        return submissionService.getSubmissionsByStudent(principal);
    }

   //submission upload
   /* @PostMapping("/submit")

    public ResponseEntity<String> submitAssignment(
            @RequestParam("assignmentId") Long assignmentId,
            @RequestParam("file") MultipartFile file) {

        try {

            // 1️⃣ Validate PDF
            if (!file.getContentType().equals("application/pdf")) {
                return ResponseEntity.badRequest().body("Only PDF allowed");
            }

            // 2️⃣ Create uploads folder if not exists
            String uploadDir = "uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // 3️⃣ Generate unique file name
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path path = Paths.get(uploadDir + fileName);
            Files.write(path, file.getBytes());

            // 4️⃣ Save submission in DB
            Submission submission = new Submission();
           // submission.setId(assignmentId);
            // get assignment from DB
            Assignment assignment = assignmentRepository
                    .findById(assignmentId)
                    .orElseThrow(() -> new RuntimeException("Assignment not found"));

            // 4️⃣ Save submission in DB

            Assignment assignmen= assignmentRepository
                    .findById(assignmentId)
                    .orElseThrow(() -> new RuntimeException("Assignment not found"));

            Submission submissio = new Submission();
            submissio.setAssignment(assignmen);
            submissio.setFilePath(path.toString());

            submissionRepository.save(submissio);

            return ResponseEntity.ok("Submission successful");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Upload failed");
        }


    }*/@PostMapping("/submit")
   public ResponseEntity<String> submitAssignment(
           @RequestParam("assignmentId") Long assignmentId,
           @RequestParam("file") MultipartFile file,
           Principal principal) {

       try {
           // Validate PDF
           if (!file.getContentType().equals("application/pdf")) {
               return ResponseEntity.badRequest().body("Only PDF allowed");
           }

           // Get student
           String email = principal.getName();
           com.example.spring_security_jwt.project1.entity.User student = userRepository.findByEmail(email)
                   .orElseThrow(() -> new RuntimeException("User not found"));

           // Get assignment
           Assignment assignment = assignmentRepository.findById(assignmentId)
                   .orElseThrow(() -> new RuntimeException("Assignment not found"));

           // Duplicate check
           if (submissionRepository.existsByAssignmentAndStudent(assignment, student)) {
               return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                       .body("You have already submitted this assignment");
           }

           // Save file to uploads
           String uploadDir = "uploads/";
           File dir = new File(uploadDir);
           if (!dir.exists()) dir.mkdirs();

           String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
           Path path = Paths.get(uploadDir + fileName);
           Files.write(path, file.getBytes());

           // Save submission in DB
           Submission submission = new Submission();
           submission.setAssignment(assignment);
           submission.setStudent(student);   // VERY IMPORTANT
           submission.setFilePath(path.toString());
           submission.setSubmittedAt(LocalDateTime.now());

           submissionRepository.save(submission);

           return ResponseEntity.ok("Submission successful");

       } catch (Exception e) {
           e.printStackTrace(); // for debugging
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                   .body("Upload failed");
       }
   }


}