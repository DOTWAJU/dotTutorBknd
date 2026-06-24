package com.dottutor.backend.admin.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateTutorRequestStatusRequest(
        @NotBlank String status,
        String tutorComment) {
}
