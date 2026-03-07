package com.example.spring_security_jwt.project1.Service;



import com.example.spring_security_jwt.project1.Dto.AssignmentRequestDTO;
import com.example.spring_security_jwt.project1.Repository.AssignmentRepository;
import com.example.spring_security_jwt.project1.Repository.UserRepository;
import com.example.spring_security_jwt.project1.entity.Assignment;
import com.example.spring_security_jwt.project1.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private UserRepository userRepository;

    // CREATE ASSIGNMENT (Only Teacher)
    public Assignment createAssignment(Assignment assignment, Principal principal) {

        // get logged in user email from token
        String email = principal.getName();

        User teacher = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (teacher.getRole() != User.Role.ROLE_TEACHER) {
            throw new RuntimeException("Only teachers can create assignments");
        }

        assignment.setTeacher(teacher);

        return assignmentRepository.save(assignment);
    }

    // VIEW ALL ASSIGNMENTS
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    //Pagination
    public Page<Assignment> getAllAssignments(int page, int size) {
        return assignmentRepository.findAll(PageRequest.of(page, size));
    }
    //updateAssigment
    public Assignment updateAssignment(Long id, AssignmentRequestDTO request, Principal principal) {

        // 1. Fetch assignment from DB
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        // 2. Ownership validation
        if (!assignment.getTeacher().getEmail().equals(principal.getName())) {
            throw new RuntimeException("You are not allowed to update this assignment");
        }

        // 3. Update fields
        assignment.setTitle(request.getTitle());
        assignment.setDescription(request.getDescription());
        assignment.setDeadline(request.getDeadline());

        // 4. Save back
        return assignmentRepository.save(assignment);
    }
    //delete

    public void deleteAssignment(Long id, Principal principal) {

        // 1. Fetch assignment from DB
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        // 2. Ownership validation
        if (!assignment.getTeacher().getEmail().equals(principal.getName())) {
            throw new RuntimeException("You are not allowed to delete this assignment");
        }

        // 3. Delete
        assignmentRepository.delete(assignment);
    }


}