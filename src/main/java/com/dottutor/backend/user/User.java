package com.dottutor.backend.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

/**
 * Authentication identity. Every student, tutor and admin has exactly one User
 * document, which holds the credentials and role. Role-specific data lives in
 * the StudentProfile / TutorProfile documents, linked by {@code email}.
 */
@Document(collection = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private String id;

    private String fullName;

    @Indexed(unique = true)
    private String email;

    /** BCrypt-hashed password. Never serialized to clients. */
    private String password;

    private Role role;

    @CreatedDate
    private Instant createdAt;
}
