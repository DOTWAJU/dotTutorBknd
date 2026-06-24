package com.dottutor.backend.helpdesk.dto;

import jakarta.validation.constraints.NotBlank;

public record RespondTicketRequest(
        @NotBlank String message) {
}
