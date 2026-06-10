package com.loangenius.auth;

import com.loangenius.auth.controller.AuthController;
import com.loangenius.auth.dto.AuthRequest;
import com.loangenius.auth.dto.AuthResponse;
import com.loangenius.auth.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class AuthControllerTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtTokenProvider tokenProvider;

    private AuthController authController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        authController = new AuthController(authenticationManager, tokenProvider);
    }

    @Test
    void shouldReturnTokenWhenLoginSucceeds() {
        AuthRequest request = new AuthRequest();
        request.setUsername("admin");
        request.setPassword("Admin@123");

        Authentication authentication = new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());
        when(authenticationManager.authenticate(any())).thenReturn(authentication);
        when(tokenProvider.generateToken(authentication)).thenReturn("token-value");

        ResponseEntity<AuthResponse> response = authController.login(request);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getToken()).isEqualTo("token-value");
        assertThat(response.getBody().getUsername()).isEqualTo("admin");
    }
}
