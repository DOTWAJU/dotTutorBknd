package com.dottutor.backend.tutorrequest;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

/** A student's request to be matched with a tutor (reviewed by an admin). */
@Document(collection = "tutor_requests")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TutorRequest {

    @Id
    private String id;

    @Indexed
    private String studentEmail;
    private String studentName;

    private String subject;
    private String level;
    private String classLevel;
    private String preferredLanguage;
    /** Online | Hybrid | In-Person */
    private String lessonMode;
    private String description;
    /** ISO date the student is available from. */
    private String availability;

    /** pending | approved | rejected */
    @Builder.Default
    private String status = "pending";

    private String tutorName;
    private String tutorComment;

    @CreatedDate
    private Instant createdAt;
}
