package com.dottutor.backend.tutor;

import com.dottutor.backend.security.CurrentUserProvider;
import com.dottutor.backend.tutor.dto.TutorUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tutors")
@RequiredArgsConstructor
public class TutorController {

    private final TutorService tutorService;
    private final CurrentUserProvider currentUserProvider;

    /** Public: approved tutors browsable by students. */
    @GetMapping
    public List<TutorProfile> listApproved() {
        return tutorService.findApproved();
    }

    @GetMapping("/me")
    public TutorProfile myProfile() {
        return tutorService.findByEmail(currentUserProvider.getCurrentEmail());
    }

    @PutMapping("/me")
    public TutorProfile updateMyProfile(@RequestBody TutorUpdateRequest request) {
        return tutorService.update(currentUserProvider.getCurrentEmail(), request);
    }

    @GetMapping("/{id}")
    public TutorProfile getById(@PathVariable String id) {
        return tutorService.findById(id);
    }
}
