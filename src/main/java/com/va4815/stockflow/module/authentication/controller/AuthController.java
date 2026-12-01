package com.va4815.stockflow.module.authentication.controller;

import com.va4815.stockflow.module.authentication.dto.request.LoginRequest;
import com.va4815.stockflow.module.authentication.dto.request.RefreshTokenRequest;
import com.va4815.stockflow.module.authentication.dto.request.RegisterRequest;
import com.va4815.stockflow.module.authentication.dto.response.AuthTokenResponse;
import com.va4815.stockflow.module.authentication.dto.response.RegisterResponse;
import com.va4815.stockflow.module.authentication.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {
        // TODO: implement user registration API
        return new ResponseEntity<>(null);
    }

    @PostMapping("/login")
    public AuthTokenResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/refresh")
    public AuthTokenResponse refresh(@Valid @RequestBody RefreshTokenRequest request) {
        // TODO: implement user refresh token API
        return new AuthTokenResponse();
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(@Valid @RequestBody RefreshTokenRequest request) {
        // TODO: implement user logout API
    }

}
