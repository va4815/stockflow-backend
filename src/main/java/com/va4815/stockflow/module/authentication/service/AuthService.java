package com.va4815.stockflow.module.authentication.service;

import com.va4815.stockflow.module.authentication.dto.request.UserRegistrationRequestDTO;
import com.va4815.stockflow.module.authentication.dto.response.UserResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private KeycloakService keycloakService;

    public AuthService(KeycloakService keycloakService) {
        this.keycloakService = keycloakService;
    }

    public UserResponseDTO register(UserRegistrationRequestDTO requestDTO) {
        // TODO: create keycloak user


        // TODO: create user account


        // TODO: send email


        return null;
    }

}
