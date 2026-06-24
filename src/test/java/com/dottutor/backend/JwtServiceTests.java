package com.dottutor.backend;

import com.dottutor.backend.security.JwtService;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link JwtService} that don't require a Spring context or MongoDB,
 * so the build stays green without external infrastructure.
 */
class JwtServiceTests {

    private final JwtService jwtService =
            new JwtService("test-secret-key-which-is-at-least-32-bytes-long!!", 3_600_000L);

    @Test
    void generatesAndValidatesToken() {
        String token = jwtService.generateToken("user@example.com", Map.of("role", "STUDENT"));

        assertEquals("user@example.com", jwtService.extractEmail(token));
        assertTrue(jwtService.isTokenValid(token, "user@example.com"));
        assertTrue(jwtService.isTokenValid(token, "USER@EXAMPLE.COM"));
    }

    @Test
    void rejectsWrongSubject() {
        String token = jwtService.generateToken("user@example.com", Map.of());
        assertFalse(jwtService.isTokenValid(token, "someone-else@example.com"));
    }

    @Test
    void rejectsGarbageToken() {
        assertFalse(jwtService.isTokenValid("not-a-real-token", "user@example.com"));
    }
}
