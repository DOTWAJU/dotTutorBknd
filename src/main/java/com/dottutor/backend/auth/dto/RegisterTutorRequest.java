package com.dottutor.backend.auth.dto;

import com.dottutor.backend.tutor.AcademicInfo;
import com.dottutor.backend.tutor.BasicInfo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterTutorRequest(
        @NotNull BasicInfo basicInfo,
        @NotNull AcademicInfo academicInfo,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 8, message = "Password must be at least 8 characters") String password) {
}
