package com.dottutor.backend.booking;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Lightweight tutor snapshot embedded in a booking. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TutorRef {
    private String tutorId;
    private String name;
    private String image;
    private String subject;
    private String lessonMode;
}
