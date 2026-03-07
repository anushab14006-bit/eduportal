package com.example.spring_security_jwt.project1.Controller;

import com.example.spring_security_jwt.project1.Service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Map<String, String>> chatWithAI(@RequestBody Map<String, Object> request) {
        String question = (String) request.get("question");
        Long assignmentId = null;

        if (request.get("assignmentId") != null && !request.get("assignmentId").toString().isEmpty()) {
            assignmentId = Long.valueOf(request.get("assignmentId").toString());
        }

        String answer = chatService.getAnswerFromAI(question, assignmentId);
        return ResponseEntity.ok(Map.of("answer", answer));
    }
}
