package com.dottutor.backend.payment.dto;

import jakarta.validation.constraints.Positive;

public record CreatePaymentRequest(
        @Positive double amount,
        String description,
        String tutorName,
        String subject,
        int lessons) {
}
