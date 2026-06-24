package com.dottutor.backend.booking.dto;

import com.dottutor.backend.booking.TutorRef;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Map;

public record CreateBookingRequest(
        @NotNull TutorRef tutor,
        String lessonTopic,
        String language,
        String description,
        List<String> selectedDates,
        Map<String, List<String>> dateTimeSlots,
        double costPerLesson,
        int duration,
        double totalCost) {
}
