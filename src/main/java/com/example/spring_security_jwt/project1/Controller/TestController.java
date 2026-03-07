package com.example.spring_security_jwt.project1.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/teacher")
   @PreAuthorize("hasAuthority('ROLE_TEACHER')")
   // @PreAuthorize("hasRole('TEACHER')")
    public String teacherApi() {

        return "Teacher API working!";
    }

    @GetMapping("/student")
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    //@PreAuthorize("hasRole('STUDENT')")
    public String studentApi() {

        return "Student API working!";
    }
}