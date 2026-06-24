package com.dottutor.backend.student;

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

/** Full student record. Linked to a {@code User} by {@code email}/{@code userId}. */
@Document(collection = "student_profiles")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {

    @Id
    private String id;

    private String userId;

    private String fullName;

    @Indexed(unique = true)
    private String email;

    private String phoneNumber;
    private String country;
    private String selectedYear;

    @Builder.Default
    private List<String> certificates = new ArrayList<>();

    private String profilePictureUrl;

    @Builder.Default
    private String status = "active"; // active | inactive

    @Builder.Default
    private int totalLessons = 0;

    @CreatedDate
    private Instant createdAt;
}
