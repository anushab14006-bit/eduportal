package com.example.spring_security_jwt.project1.Controller;

import com.example.spring_security_jwt.project1.Dto.AssignmentRequestDTO;
import com.example.spring_security_jwt.project1.Dto.PaginationRequestDTO;
import com.example.spring_security_jwt.project1.Service.AssignmentService;
import com.example.spring_security_jwt.project1.entity.Assignment;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    // Create assignment (teacher only)
    @PostMapping
    @PreAuthorize("hasRole('TEACHER')")
    public Assignment createAssignment(@Valid @RequestBody AssignmentRequestDTO request, Principal principal) {
        return assignmentService.createAssignment(request, principal.getName());
    }

    // View all assignments (teacher + student)
    @GetMapping
    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    // Pagination
    @PostMapping("/list")
    public Page<Assignment> getAssignments(@Valid @RequestBody PaginationRequestDTO request) {
        return assignmentService.getAllAssignments(request.getPage(), request.getSize());
    }

    // Update (teacher who owns it)
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Assignment updateAssignment(@PathVariable Long id,
                                       @Valid @RequestBody AssignmentRequestDTO request,
                                       Principal principal) {
        return assignmentService.updateAssignment(id, request, principal.getName());
    }

    // Delete (teacher who owns it)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('TEACHER')")
    public Map<String, String> deleteAssignment(@PathVariable Long id, Principal principal) {
        assignmentService.deleteAssignment(id, principal.getName());
        return Map.of("message", "Assignment deleted successfully");
    }
}
