package com.dottutor.backend.tutor.dto;

import com.dottutor.backend.tutor.AcademicInfo;
import com.dottutor.backend.tutor.BasicInfo;

/** Partial update of a tutor profile; null sections are left unchanged. */
public record TutorUpdateRequest(
        BasicInfo basicInfo,
        AcademicInfo academicInfo) {
}
