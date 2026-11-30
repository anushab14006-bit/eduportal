package com.example.spring_security_jwt.project1.Controller;

import com.example.spring_security_jwt.project1.Service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Map<String, String>> chatWithAI(@RequestBody Map<String, Object> request) {
        Object rawQuestion = request.get("question");
        if (!(rawQuestion instanceof String) || ((String) rawQuestion).isBlank()) {
            throw new com.example.spring_security_jwt.project1.Exception.ApiException(
                    org.springframework.http.HttpStatus.BAD_REQUEST, "Question cannot be empty");
        }
        String question = (String) rawQuestion;
        if (question.length() > 1000) {
            throw new com.example.spring_security_jwt.project1.Exception.ApiException(
                    org.springframework.http.HttpStatus.BAD_REQUEST, "Question is too long (max 1000 characters)");
        }
        Long assignmentId = null;

        if (request.get("assignmentId") != null && !request.get("assignmentId").toString().isEmpty()) {
            assignmentId = Long.valueOf(request.get("assignmentId").toString());
        }

        String answer = chatService.getAnswerFromAI(question, assignmentId);
        return ResponseEntity.ok(Map.of("answer", answer));
    }
}
