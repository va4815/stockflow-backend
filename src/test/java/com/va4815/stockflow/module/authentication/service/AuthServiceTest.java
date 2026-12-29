package com.va4815.stockflow.module.authentication.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @Mock
    private KeycloakService keycloakService;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_shouldCreateKeycloakUserAndUserAccountUserAndSendEmail_whenRequestIsValid() {

    }

    @Test
    void register_shouldReturnBadRequest_whenEmailFormatIsInvalid() {

    }

    @Test
    void register_shouldReturnConflict_whenUsernameAlreadyExists() {

    }

    @Test
    void register_shouldReturnConflict_whenEmailAlreadyExists() {

    }

    @Test
    void register_shouldNotCreateKeycloakUser_whenKeycloakCreationFails() {

    }

    @Test
    void register_shouldReturnOriginalError_whenKeycloakCleanUpFails() {

    }

    @Test
    void register_shouldDeleteKeycloakUser_whenUserAccountCreationFails() {

    }

}
