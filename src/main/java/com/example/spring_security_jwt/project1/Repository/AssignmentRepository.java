package com.example.spring_security_jwt.project1.Repository;


import com.example.spring_security_jwt.project1.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
}