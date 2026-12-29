package com.va4815.stockflow.module.authentication.controller;

import com.va4815.stockflow.module.authentication.dto.request.UserRegistrationRequestDTO;
import com.va4815.stockflow.module.authentication.dto.response.UserResponseDTO;
import com.va4815.stockflow.module.authentication.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/{version}/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO register(@Valid @RequestBody UserRegistrationRequestDTO requestDTO) {
        return authService.register(requestDTO);
    }

    @PostMapping("/login")
    public void login() {

    }


}
