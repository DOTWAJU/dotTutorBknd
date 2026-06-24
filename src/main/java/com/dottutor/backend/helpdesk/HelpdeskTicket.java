package com.dottutor.backend.helpdesk;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/** A support ticket raised by a student or tutor. */
@Document(collection = "helpdesk_tickets")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HelpdeskTicket {

    @Id
    private String id;

    private String ticketNumber;

    @Indexed
    private String ownerEmail;
    private String ownerRole;

    private String subject;
    /** General Support | Bookings | Account | Getting Started | Student Matching | Tutor Request */
    private String category;
    private String description;

    /** Open | In Progress | Resolved | Closed | Pending */
    @Builder.Default
    private String status = "Open";

    /** Low | Medium | High | Urgent */
    @Builder.Default
    private String priority = "Medium";

    @Builder.Default
    private List<TicketResponse> responses = new ArrayList<>();

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
