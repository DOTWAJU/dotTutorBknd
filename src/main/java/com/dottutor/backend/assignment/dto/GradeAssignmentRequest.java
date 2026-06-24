package com.dottutor.backend.assignment.dto;

import jakarta.validation.constraints.NotNull;

public record GradeAssignmentRequest(
        @NotNull Integer score,
        String feedback) {
}
