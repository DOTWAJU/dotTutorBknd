package com.dottutor.backend.assignment;

import com.dottutor.backend.common.model.FileRef;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/** An assignment created by a tutor for a student, plus its submission and grade. */
@Document(collection = "assignments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Assignment {

    @Id
    private String id;

    private String title;
    private String instructions;
    private Instant dueDate;
    private int totalPoints;
    private String subject;

    @Indexed
    private String tutorEmail;
    private String tutorName;

    @Indexed
    private String studentEmail;
    private String studentName;

    @Builder.Default
    private List<FileRef> attachments = new ArrayList<>();

    @Builder.Default
    private AssignmentStatus status = AssignmentStatus.PENDING;

    // Submission
    private Instant submittedDate;
    private String submittedComment;
    @Builder.Default
    private List<FileRef> submittedFiles = new ArrayList<>();

    // Grading
    private Integer score;
    private String feedback;
    private Instant gradedAt;

    @CreatedDate
    private Instant createdAt;
}
