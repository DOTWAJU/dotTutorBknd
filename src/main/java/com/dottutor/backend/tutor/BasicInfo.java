package com.dottutor.backend.tutor;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Tutor personal details. Embedded inside {@link TutorProfile}. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BasicInfo {
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
    private String gender;
}
