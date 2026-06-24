package com.dottutor.backend.helpdesk.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateTicketRequest(
        @NotBlank String subject,
        String category,
        @NotBlank String description,
        String priority) {
}
