package com.dottutor.backend.tutorrequest;

import com.dottutor.backend.security.CurrentUserProvider;
import com.dottutor.backend.tutorrequest.dto.CreateTutorRequestRequest;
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
@RequestMapping("/api/tutor-requests")
@RequiredArgsConstructor
public class TutorRequestController {

    private final TutorRequestService tutorRequestService;
    private final CurrentUserProvider currentUserProvider;

    @GetMapping
    public List<TutorRequest> myRequests() {
        return tutorRequestService.findForStudent(currentUserProvider.getCurrentEmail());
    }

    @PostMapping
    public ResponseEntity<TutorRequest> create(@Valid @RequestBody CreateTutorRequestRequest request) {
        TutorRequest created = tutorRequestService.create(currentUserProvider.getCurrentUser(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public TutorRequest getById(@PathVariable String id) {
        return tutorRequestService.findById(id);
    }
}
