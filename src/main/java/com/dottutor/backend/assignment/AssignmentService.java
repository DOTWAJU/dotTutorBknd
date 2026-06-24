package com.dottutor.backend.assignment;

import com.dottutor.backend.assignment.dto.CreateAssignmentRequest;
import com.dottutor.backend.assignment.dto.GradeAssignmentRequest;
import com.dottutor.backend.assignment.dto.SubmitAssignmentRequest;
import com.dottutor.backend.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public Assignment create(String tutorEmail, String tutorName, CreateAssignmentRequest request) {
        Assignment assignment = Assignment.builder()
                .title(request.title())
                .instructions(request.instructions())
                .dueDate(request.dueDate())
                .totalPoints(request.totalPoints())
                .subject(request.subject())
                .tutorEmail(tutorEmail)
                .tutorName(tutorName)
                .studentEmail(request.studentEmail().trim().toLowerCase())
                .studentName(request.studentName())
                .attachments(request.attachments() == null ? new ArrayList<>() : request.attachments())
                .status(AssignmentStatus.PENDING)
                .build();
        return assignmentRepository.save(assignment);
    }

    public List<Assignment> findForStudent(String studentEmail) {
        return assignmentRepository.findByStudentEmailIgnoreCaseOrderByCreatedAtDesc(studentEmail);
    }

    public List<Assignment> findForTutor(String tutorEmail) {
        return assignmentRepository.findByTutorEmailIgnoreCaseOrderByCreatedAtDesc(tutorEmail);
    }

    public Assignment findById(String id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment", id));
    }

    public Assignment submit(String id, SubmitAssignmentRequest request) {
        Assignment assignment = findById(id);
        assignment.setSubmittedComment(request.comment());
        assignment.setSubmittedFiles(request.files() == null ? new ArrayList<>() : request.files());
        assignment.setSubmittedDate(Instant.now());
        assignment.setStatus(AssignmentStatus.SUBMITTED);
        return assignmentRepository.save(assignment);
    }

    public Assignment grade(String id, GradeAssignmentRequest request) {
        Assignment assignment = findById(id);
        assignment.setScore(request.score());
        assignment.setFeedback(request.feedback());
        assignment.setGradedAt(Instant.now());
        assignment.setStatus(AssignmentStatus.GRADED);
        return assignmentRepository.save(assignment);
    }
}
