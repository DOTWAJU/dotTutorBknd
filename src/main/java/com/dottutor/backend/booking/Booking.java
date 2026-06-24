package com.dottutor.backend.booking;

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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** A student's booking of one or more lessons with a tutor. */
@Document(collection = "bookings")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    private String id;

    /** Email of the student who owns this booking. */
    @Indexed
    private String studentEmail;

    private TutorRef tutor;

    private String lessonTopic;
    private String language;
    private String description;

    /** Selected lesson dates as ISO-8601 strings. */
    @Builder.Default
    private List<String> selectedDates = new ArrayList<>();

    /** ISO date -> chosen time-slot labels, e.g. {"2026-07-01": ["9-10 AM"]}. */
    @Builder.Default
    private Map<String, List<String>> dateTimeSlots = new HashMap<>();

    private double costPerLesson;
    private int duration;
    private double totalCost;

    @Builder.Default
    private List<String> completedDates = new ArrayList<>();

    @Builder.Default
    private int completedCount = 0;

    /** upcoming | live | completed */
    @Builder.Default
    private String status = "upcoming";

    private Instant bookingDate;

    @CreatedDate
    private Instant createdAt;
}
