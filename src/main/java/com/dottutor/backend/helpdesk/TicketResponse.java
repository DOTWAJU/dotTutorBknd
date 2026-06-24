package com.dottutor.backend.helpdesk;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/** A single message in a helpdesk ticket thread. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponse {
    private String author;
    private String authorRole;
    private String message;
    private Instant createdAt;
}
