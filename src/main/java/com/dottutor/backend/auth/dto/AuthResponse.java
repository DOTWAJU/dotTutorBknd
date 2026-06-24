package com.dottutor.backend.auth.dto;

/** Returned on successful login/registration. {@code userType} matches the frontend union. */
public record AuthResponse(
        String token,
        long expiresInMs,
        String userId,
        String fullName,
        String email,
        String userType) {
}
