package com.dottutor.backend.common.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Reference to an uploaded file (actual bytes stored out of band). */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileRef {
    private String name;
    private String size;
    private String url;
}
