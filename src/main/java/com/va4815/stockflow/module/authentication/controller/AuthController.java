package com.va4815.stockflow.module.authentication.controller;

import com.va4815.stockflow.module.authentication.dto.request.UserRegistrationRequestDTO;
import com.va4815.stockflow.module.authentication.dto.response.UserResponseDTO;
import com.va4815.stockflow.module.authentication.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/{version}/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody UserRegistrationRequestDTO requestDTO) {
        return authService.register(requestDTO);
    }

    @PostMapping("/login")
    public void login() {

    }


}
