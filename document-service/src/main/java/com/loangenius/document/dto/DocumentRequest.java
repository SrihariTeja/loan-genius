package com.loangenius.document.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DocumentRequest {
    @NotBlank
    private String loanReference;

    @NotBlank
    private String fileName;

    @NotBlank
    private String contentType;
}
