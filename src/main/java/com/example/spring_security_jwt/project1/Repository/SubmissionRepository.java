package com.example.spring_security_jwt.project1.Repository;
import com.example.spring_security_jwt.project1.entity.Assignment;
import com.example.spring_security_jwt.project1.entity.Submission;
import com.example.spring_security_jwt.project1.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission,Long>{
    List<Submission> findByAssignmentId(Long assignmentId);

    List<Submission> findByStudentId(Long studentId);

    boolean existsByAssignmentAndStudent(Assignment assignment, User student);

}
