package com.dottutor.backend.assignment.dto;

import com.dottutor.backend.common.model.FileRef;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;
import java.util.List;

public record CreateAssignmentRequest(
        @NotBlank String title,
        String instructions,
        Instant dueDate,
        int totalPoints,
        String subject,
        @NotBlank String studentEmail,
        String studentName,
        List<FileRef> attachments) {
}
