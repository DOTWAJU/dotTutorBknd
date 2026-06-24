package com.dottutor.backend.tutor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

/** Full tutor record. Linked to a {@code User} by {@code email}/{@code userId}. */
@Document(collection = "tutor_profiles")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TutorProfile {

    @Id
    private String id;

    private String userId;

    private String fullName;

    @Indexed(unique = true)
    private String email;

    private String phoneNumber;
    private String address;
    private String gender;

    private BasicInfo basicInfo;
    private AcademicInfo academicInfo;

    @Builder.Default
    private TutorStatus status = TutorStatus.PENDING;

    /** Whether the tutor account has been activated/approved for teaching. */
    @Builder.Default
    private boolean activated = false;

    @Builder.Default
    private double rating = 0.0;
    @Builder.Default
    private int reviews = 0;
    @Builder.Default
    private int totalLessons = 0;
    @Builder.Default
    private double earnings = 0.0;

    @CreatedDate
    private Instant createdAt;
}
