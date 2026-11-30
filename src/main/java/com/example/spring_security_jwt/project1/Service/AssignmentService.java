package com.example.spring_security_jwt.project1.Service;

import com.example.spring_security_jwt.project1.Dto.AssignmentRequestDTO;
import com.example.spring_security_jwt.project1.Exception.ApiException;
import com.example.spring_security_jwt.project1.Repository.AssignmentRepository;
import com.example.spring_security_jwt.project1.Repository.UserRepository;
import com.example.spring_security_jwt.project1.entity.Assignment;
import com.example.spring_security_jwt.project1.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public AssignmentService(AssignmentRepository assignmentRepository, UserRepository userRepository) {
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    // Create assignment (teacher only; the controller also enforces the role)
    public Assignment createAssignment(AssignmentRequestDTO request, String email) {

        User teacher = userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        if (teacher.getRole() != User.Role.ROLE_TEACHER) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only teachers can create assignments");
        }

        // Fields are copied one by one from the DTO, so a client cannot set id/teacher directly.
        Assignment assignment = new Assignment();
        assignment.setTitle(request.getTitle().trim());
        assignment.setDescription(request.getDescription());
        assignment.setDeadline(request.getDeadline());
        assignment.setTeacher(teacher);

        return assignmentRepository.save(assignment);
    }

    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public Page<Assignment> getAllAssignments(int page, int size) {
        return assignmentRepository.findAll(PageRequest.of(page, size));
    }

    public Assignment updateAssignment(Long id, AssignmentRequestDTO request, String email) {

        Assignment assignment = getOwnedAssignment(id, email, "update");

        assignment.setTitle(request.getTitle().trim());
        assignment.setDescription(request.getDescription());
        assignment.setDeadline(request.getDeadline());

        return assignmentRepository.save(assignment);
    }

    public void deleteAssignment(Long id, String email) {
        Assignment assignment = getOwnedAssignment(id, email, "delete");
        assignmentRepository.delete(assignment);
    }

    private Assignment getOwnedAssignment(Long id, String email, String action) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Assignment not found"));

        if (assignment.getTeacher() == null || !assignment.getTeacher().getEmail().equals(email)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "You are not allowed to " + action + " this assignment");
        }
        return assignment;
    }
}
