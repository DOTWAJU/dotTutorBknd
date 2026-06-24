package com.dottutor.backend.tutorrequest;

import com.dottutor.backend.common.exception.ResourceNotFoundException;
import com.dottutor.backend.tutorrequest.dto.CreateTutorRequestRequest;
import com.dottutor.backend.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TutorRequestService {

    private final TutorRequestRepository tutorRequestRepository;

    public TutorRequest create(User student, CreateTutorRequestRequest request) {
        TutorRequest tutorRequest = TutorRequest.builder()
                .studentEmail(student.getEmail())
                .studentName(student.getFullName())
                .subject(request.subject())
                .level(request.level())
                .classLevel(request.classLevel())
                .preferredLanguage(request.preferredLanguage())
                .lessonMode(request.lessonMode())
                .description(request.description())
                .availability(request.availability())
                .status("pending")
                .build();
        return tutorRequestRepository.save(tutorRequest);
    }

    public List<TutorRequest> findForStudent(String studentEmail) {
        return tutorRequestRepository.findByStudentEmailIgnoreCaseOrderByCreatedAtDesc(studentEmail);
    }

    public List<TutorRequest> findAll() {
        return tutorRequestRepository.findAll();
    }

    public TutorRequest findById(String id) {
        return tutorRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tutor request", id));
    }

    public TutorRequest updateStatus(String id, String status, String tutorComment) {
        TutorRequest tutorRequest = findById(id);
        tutorRequest.setStatus(status);
        if (tutorComment != null) {
            tutorRequest.setTutorComment(tutorComment);
        }
        return tutorRequestRepository.save(tutorRequest);
    }
}
