package com.dottutor.backend.student;

import com.dottutor.backend.common.exception.ResourceNotFoundException;
import com.dottutor.backend.student.dto.StudentUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public List<StudentProfile> findAll() {
        return studentRepository.findAll();
    }

    public StudentProfile findById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
    }

    public StudentProfile findByEmail(String email) {
        return studentRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found for " + email));
    }

    public StudentProfile update(String email, StudentUpdateRequest request) {
        StudentProfile profile = findByEmail(email);
        if (request.fullName() != null) profile.setFullName(request.fullName());
        if (request.phoneNumber() != null) profile.setPhoneNumber(request.phoneNumber());
        if (request.country() != null) profile.setCountry(request.country());
        if (request.selectedYear() != null) profile.setSelectedYear(request.selectedYear());
        if (request.certificates() != null) profile.setCertificates(request.certificates());
        if (request.profilePictureUrl() != null) profile.setProfilePictureUrl(request.profilePictureUrl());
        if (request.status() != null) profile.setStatus(request.status());
        return studentRepository.save(profile);
    }
}
