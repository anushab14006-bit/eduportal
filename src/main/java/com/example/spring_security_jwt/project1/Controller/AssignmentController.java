package com.example.spring_security_jwt.project1.Controller;


import com.example.spring_security_jwt.project1.Dto.AssignmentRequestDTO;
import com.example.spring_security_jwt.project1.Dto.PaginationRequestDTO;
import com.example.spring_security_jwt.project1.entity.Assignment;
import com.example.spring_security_jwt.project1.Service.AssignmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    // Create Assignment (Teacher only)
    @PostMapping
    public Assignment createAssignment(@RequestBody Assignment assignment,
                                       Principal principal) {
        return assignmentService.createAssignment(assignment, principal);
    }

    // View All Assignments (Teacher + Student)
    @GetMapping
    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }
    //Pagination
    @PostMapping("/list")
    public Page<Assignment> getAssignments(
            @Valid @RequestBody PaginationRequestDTO request) {

        return assignmentService.getAllAssignments(
                request.getPage(),
                request.getSize()
        );
    }
    // update
    @PutMapping("/{id}")
    public Assignment updateAssignment(
            @PathVariable Long id,
            @RequestBody AssignmentRequestDTO request,
            Principal principal) {

        return assignmentService.updateAssignment(id, request, principal);
    }
    // delete
    @DeleteMapping("/{id}")
    public String deleteAssignment(@PathVariable Long id, Principal principal) {
        assignmentService.deleteAssignment(id, principal);
        return "Assignment deleted successfully";
    }
}
