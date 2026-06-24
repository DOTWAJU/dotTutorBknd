package com.dottutor.backend.tutor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/** Tutor educational/professional details. Embedded inside {@link TutorProfile}. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcademicInfo {
    private String biography;
    private List<String> subjectsToTeach;
    private List<String> levelsOfEducation;
    private String languages;
    private String highestDegree;
    private String lessonMode;     // Online | In-Person | Hybrid
    private String currency;       // Dollars ($) | Pounds (£) | Naira (₦)
    private String costPerLesson;
    private String courseOfStudy;
    private String institution;
    private String graduationYear;
    /** URL/reference to an uploaded CV (file upload handled out of band). */
    private String cvResumeUrl;
    private List<String> availableDays;
    /** Day name -> list of time-slot labels, e.g. {"Monday": ["9:00 AM", "10:00 AM"]}. */
    private Map<String, List<String>> availableTimes;
    // Payout details
    private String accountNumber;
    private String bankName;
    private String accountName;
}
