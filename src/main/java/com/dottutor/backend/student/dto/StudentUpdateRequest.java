package com.dottutor.backend.student.dto;

import java.util.List;

/** Partial update of a student profile; null fields are left unchanged. */
public record StudentUpdateRequest(
        String fullName,
        String phoneNumber,
        String country,
        String selectedYear,
        List<String> certificates,
        String profilePictureUrl,
        String status) {
}
