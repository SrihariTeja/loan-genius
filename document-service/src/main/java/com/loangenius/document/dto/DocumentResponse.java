package com.loangenius.document.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.Instant;

@Getter
@AllArgsConstructor
public class DocumentResponse {
    private final Long id;
    private final String loanReference;
    private final String fileName;
    private final String contentType;
    private final Instant uploadedAt;
}
