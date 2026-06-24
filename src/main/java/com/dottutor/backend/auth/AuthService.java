package com.dottutor.backend.auth;

import com.dottutor.backend.auth.dto.AuthResponse;
import com.dottutor.backend.auth.dto.LoginRequest;
import com.dottutor.backend.auth.dto.RegisterStudentRequest;
import com.dottutor.backend.auth.dto.RegisterTutorRequest;
import com.dottutor.backend.common.exception.BadRequestException;
import com.dottutor.backend.security.JwtService;
import com.dottutor.backend.student.StudentProfile;
import com.dottutor.backend.student.StudentRepository;
import com.dottutor.backend.tutor.TutorProfile;
import com.dottutor.backend.tutor.TutorRepository;
import com.dottutor.backend.tutor.TutorStatus;
import com.dottutor.backend.user.Role;
import com.dottutor.backend.user.User;
import com.dottutor.backend.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final TutorRepository tutorRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse registerStudent(RegisterStudentRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new BadRequestException("An account with this email already exists");
        }

        User user = userRepository.save(User.builder()
                .fullName(request.fullName())
                .email(email)
                .password(passwordEncoder.encode(request.password()))
                .role(Role.STUDENT)
                .build());

        studentRepository.save(StudentProfile.builder()
                .userId(user.getId())
                .fullName(request.fullName())
                .email(email)
                .phoneNumber(request.phoneNumber())
                .country(request.country())
                .selectedYear(request.selectedYear())
                .build());

        return buildAuthResponse(user);
    }

    public AuthResponse registerTutor(RegisterTutorRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new BadRequestException("An account with this email already exists");
        }

        var basicInfo = request.basicInfo();
        String fullName = basicInfo.getFullName() != null && !basicInfo.getFullName().isBlank()
                ? basicInfo.getFullName()
                : (safe(basicInfo.getFirstName()) + " " + safe(basicInfo.getLastName())).trim();

        User user = userRepository.save(User.builder()
                .fullName(fullName)
                .email(email)
                .password(passwordEncoder.encode(request.password()))
                .role(Role.TUTOR)
                .build());

        tutorRepository.save(TutorProfile.builder()
                .userId(user.getId())
                .fullName(fullName)
                .email(email)
                .phoneNumber(basicInfo.getPhoneNumber())
                .address(basicInfo.getAddress())
                .gender(basicInfo.getGender())
                .basicInfo(basicInfo)
                .academicInfo(request.academicInfo())
                .status(TutorStatus.PENDING)
                .activated(false)
                .build());

        return buildAuthResponse(user);
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();
        // Throws BadCredentialsException (-> 401) on failure.
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.password()));

        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        return buildAuthResponse(user);
    }

    private AuthResponse buildAuthResponse(User user) {
        String userType = user.getRole().name().toLowerCase();
        String token = jwtService.generateToken(user.getEmail(), Map.of(
                "userId", user.getId(),
                "role", user.getRole().name(),
                "fullName", user.getFullName() == null ? "" : user.getFullName()));

        return new AuthResponse(
                token,
                jwtService.getExpirationMs(),
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                userType);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
