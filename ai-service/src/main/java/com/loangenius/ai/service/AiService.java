package com.loangenius.ai.service;

import com.loangenius.ai.client.GeminiClient;
import com.loangenius.ai.dto.AiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AiService {

    private final GeminiClient geminiClient;

    public Mono<AiResponse> generateInsight(String prompt) {
        return geminiClient.processPrompt(prompt);
    }
}
