package com.loangenius.ai.client;

import com.loangenius.ai.dto.AiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class GeminiClient {

    private final WebClient.Builder webClientBuilder;

    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    public Mono<AiResponse> processPrompt(String prompt) {
        return webClientBuilder.build()
                .post()
                .uri(geminiApiUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + geminiApiKey)
                .body(BodyInserters.fromValue(Map.of("prompt", prompt, "model", "gemini-1.5")))
                .retrieve()
                .bodyToMono(Map.class)
                .map(body -> new AiResponse("gemini-1.5", body.getOrDefault("output", "No answer returned").toString()));
    }
}
