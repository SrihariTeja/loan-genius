package com.loangenius.ai;

import com.loangenius.ai.client.GeminiClient;
import com.loangenius.ai.dto.AiResponse;
import com.loangenius.ai.service.AiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

class AiServiceTest {

    @Mock
    private GeminiClient geminiClient;

    private AiService aiService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        aiService = new AiService(geminiClient);
    }

    @Test
    void shouldReturnAiResponseFromGeminiClient() {
        when(geminiClient.processPrompt(anyString())).thenReturn(Mono.just(new AiResponse("gemini-1.5", "output text")));

        AiResponse response = aiService.generateInsight("test prompt").block();

        assertThat(response).isNotNull();
        assertThat(response.getOutput()).isEqualTo("output text");
    }
}
