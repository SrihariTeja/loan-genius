package com.loangenius.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AiResponse {
    private final String model;
    private final String output;
}
