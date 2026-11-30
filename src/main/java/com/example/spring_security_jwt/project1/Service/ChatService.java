package com.example.spring_security_jwt.project1.Service;

import com.example.spring_security_jwt.project1.Repository.AssignmentRepository;
import com.example.spring_security_jwt.project1.entity.Assignment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ChatService.class);

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Value("${gemini.api.key:YOUR_GEMINI_API_KEY}")
    private String geminiApiKey;

    private final String GEMINI_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent";

    public String getAnswerFromAI(String question, Long assignmentId) {
        String prompt = "You are an AI teaching assistant. Be specifically helpful but do not give the direct answer to homework questions, rather guide the student.\n\n";

        if (assignmentId != null) {
            Assignment assignment = assignmentRepository.findById(assignmentId).orElse(null);
            if (assignment != null) {
                prompt += "The student is asking about this assignment:\n";
                prompt += "Title: " + assignment.getTitle() + "\n";
                prompt += "Description: " + assignment.getDescription() + "\n\n";
            }
        }

        prompt += "Student's Question: " + question;

        if (geminiApiKey == null || geminiApiKey.trim().isEmpty() || geminiApiKey.equals("YOUR_GEMINI_API_KEY")) {
            return "🤖 AI Assistant Error: The administrator has not configured the Google Gemini API Key in the application properties. Please configure it to use this feature.";
        }

        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("x-goog-api-key", geminiApiKey); // header, so the key never appears in URLs or logs

            // Construct Gemini Payload
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("contents", List.of(
                    Map.of("parts", List.of(
                            Map.of("text", prompt)
                    ))
            ));

            ObjectMapper mapper = new ObjectMapper();
            String jsonBody = mapper.writeValueAsString(requestBody);

            HttpEntity<String> request = new HttpEntity<>(jsonBody, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(GEMINI_URL, request, Map.class);

            // Parse response
            Map<String, Object> body = response.getBody();
            if (body != null && body.containsKey("candidates")) {
                List<Map<String, Object>> candidates = (List<Map<String, Object>>) body.get("candidates");
                if (!candidates.isEmpty()) {
                    Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
                    List<Map<String, String>> parts = (List<Map<String, String>>) content.get("parts");
                    if (!parts.isEmpty()) {
                        return parts.get(0).get("text");
                    }
                }
            }
            return "Sorry, I couldn't generate an answer right now.";

        } catch (Exception e) {
            log.error("Gemini request failed: {}", e.getClass().getSimpleName());
            return "Sorry, the AI assistant is unavailable right now. Please try again later.";
        }
    }
}
