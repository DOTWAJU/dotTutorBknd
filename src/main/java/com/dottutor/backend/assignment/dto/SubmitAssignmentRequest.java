package com.dottutor.backend.assignment.dto;

import com.dottutor.backend.common.model.FileRef;

import java.util.List;

public record SubmitAssignmentRequest(
        String comment,
        List<FileRef> files) {
}
