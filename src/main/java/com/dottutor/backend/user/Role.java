package com.dottutor.backend.user;

/**
 * The three roles supported by the DotTutor platform. Mirrors the frontend's
 * {@code userType} union: 'student' | 'tutor' | 'admin'.
 */
public enum Role {
    STUDENT,
    TUTOR,
    ADMIN
}
