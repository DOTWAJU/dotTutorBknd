package com.dottutor.backend.tutorrequest.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateTutorRequestRequest(
        @NotBlank String subject,
        String level,
        String classLevel,
        String preferredLanguage,
        String lessonMode,
        String description,
        String availability) {
}
