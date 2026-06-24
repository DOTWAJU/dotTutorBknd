package com.dottutor.backend.payment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

/** A payment made by a student for lessons. */
@Document(collection = "payments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    private String id;

    @Indexed
    private String studentEmail;

    private double amount;

    /** Completed | Pending | Failed */
    @Builder.Default
    private String status = "Completed";

    private String description;
    private String tutorName;
    private String subject;
    private int lessons;

    private Instant date;

    @CreatedDate
    private Instant createdAt;
}
