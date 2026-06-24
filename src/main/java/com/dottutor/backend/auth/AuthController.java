package com.dottutor.backend.auth;

import com.dottutor.backend.auth.dto.AuthResponse;
import com.dottutor.backend.auth.dto.LoginRequest;
import com.dottutor.backend.auth.dto.RegisterStudentRequest;
import com.dottutor.backend.auth.dto.RegisterTutorRequest;
import com.dottutor.backend.security.CurrentUserProvider;
import com.dottutor.backend.user.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final CurrentUserProvider currentUserProvider;

    @PostMapping("/register/student")
    public ResponseEntity<AuthResponse> registerStudent(@Valid @RequestBody RegisterStudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerStudent(request));
    }

    @PostMapping("/register/tutor")
    public ResponseEntity<AuthResponse> registerTutor(@Valid @RequestBody RegisterTutorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerTutor(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> me() {
        User user = currentUserProvider.getCurrentUser();
        return ResponseEntity.ok(Map.of(
                "userId", user.getId(),
                "fullName", user.getFullName(),
                "email", user.getEmail(),
                "userType", user.getRole().name().toLowerCase()));
    }
}
