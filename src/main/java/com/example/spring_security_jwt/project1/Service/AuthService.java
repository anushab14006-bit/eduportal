package com.example.spring_security_jwt.project1.Service;

import com.example.spring_security_jwt.project1.Dto.LoginRequest;
import com.example.spring_security_jwt.project1.Dto.RegisterRequest;
import com.example.spring_security_jwt.project1.Exception.ApiException;
import com.example.spring_security_jwt.project1.Repository.UserRepository;
import com.example.spring_security_jwt.project1.Security.JwtUtil;
import com.example.spring_security_jwt.project1.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final String teacherInviteCode;

    public AuthService(UserRepository userRepository,
                       JwtUtil jwtUtil,
                       PasswordEncoder passwordEncoder,
                       @Value("${app.teacher-invite-code:}") String teacherInviteCode) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.teacherInviteCode = teacherInviteCode;
    }

    public String register(RegisterRequest request) {

        String email = request.getEmail().trim();

        if (userRepository.findByEmail(email).isPresent()) {
            throw new ApiException(HttpStatus.CONFLICT, "Email already registered");
        }

        User.Role role = parseRole(request.getRole());

        // Anyone can sign up as a student. Teachers need the invite code,
        // so a student cannot simply send "ROLE_TEACHER" and gain teacher access.
        if (role == User.Role.ROLE_TEACHER && !isValidInviteCode(request.getInviteCode())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "A valid teacher invite code is required");
        }

        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        userRepository.save(user);

        return "User Registered Successfully";
    }

    public Map<String, String> login(LoginRequest request) {

        // Same message for wrong email and wrong password, so attackers cannot find valid emails.
        User user = userRepository.findByEmail(request.getEmail().trim())
                .filter(u -> passwordEncoder.matches(request.getPassword(), u.getPassword()))
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));

        Map<String, String> result = new HashMap<>();
        result.put("token", jwtUtil.generateToken(user.getEmail(), user.getRole().name()));
        result.put("role", user.getRole().name());
        return result;
    }

    private User.Role parseRole(String raw) {
        String r = raw.trim().toUpperCase();
        if (!r.startsWith("ROLE_")) {
            r = "ROLE_" + r;
        }
        try {
            return User.Role.valueOf(r);
        } catch (IllegalArgumentException e) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Role must be STUDENT or TEACHER");
        }
    }

    private boolean isValidInviteCode(String provided) {
        if (teacherInviteCode == null || teacherInviteCode.isBlank() || provided == null) {
            return false; // teacher sign-up disabled unless an invite code is configured
        }
        return MessageDigest.isEqual(
                teacherInviteCode.getBytes(StandardCharsets.UTF_8),
                provided.getBytes(StandardCharsets.UTF_8));
    }
}
