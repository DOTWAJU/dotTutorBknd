package com.dottutor.backend.assignment;

import com.dottutor.backend.assignment.dto.CreateAssignmentRequest;
import com.dottutor.backend.assignment.dto.GradeAssignmentRequest;
import com.dottutor.backend.assignment.dto.SubmitAssignmentRequest;
import com.dottutor.backend.security.CurrentUserProvider;
import com.dottutor.backend.user.Role;
import com.dottutor.backend.user.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final CurrentUserProvider currentUserProvider;

    /** Tutors see assignments they created; students see assignments addressed to them. */
    @GetMapping
    public List<Assignment> myAssignments() {
        User user = currentUserProvider.getCurrentUser();
        if (user.getRole() == Role.TUTOR) {
            return assignmentService.findForTutor(user.getEmail());
        }
        return assignmentService.findForStudent(user.getEmail());
    }

    @GetMapping("/{id}")
    public Assignment getById(@PathVariable String id) {
        return assignmentService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Assignment> create(@Valid @RequestBody CreateAssignmentRequest request) {
        User tutor = currentUserProvider.getCurrentUser();
        Assignment created = assignmentService.create(tutor.getEmail(), tutor.getFullName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/{id}/submit")
    public Assignment submit(@PathVariable String id, @RequestBody SubmitAssignmentRequest request) {
        return assignmentService.submit(id, request);
    }

    @PostMapping("/{id}/grade")
    public Assignment grade(@PathVariable String id, @Valid @RequestBody GradeAssignmentRequest request) {
        return assignmentService.grade(id, request);
    }
}
