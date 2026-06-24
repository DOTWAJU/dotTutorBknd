package com.dottutor.backend.student;

import com.dottutor.backend.security.CurrentUserProvider;
import com.dottutor.backend.student.dto.StudentUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final CurrentUserProvider currentUserProvider;

    @GetMapping("/me")
    public StudentProfile myProfile() {
        return studentService.findByEmail(currentUserProvider.getCurrentEmail());
    }

    @PutMapping("/me")
    public StudentProfile updateMyProfile(@RequestBody StudentUpdateRequest request) {
        return studentService.update(currentUserProvider.getCurrentEmail(), request);
    }

    @GetMapping("/{id}")
    public StudentProfile getById(@PathVariable String id) {
        return studentService.findById(id);
    }
}
