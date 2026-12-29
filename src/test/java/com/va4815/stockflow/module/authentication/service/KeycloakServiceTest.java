package com.va4815.stockflow.module.authentication.service;

import com.va4815.stockflow.module.authentication.dto.response.KcUserResponseDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class KeycloakServiceTest {

    @InjectMocks
    private KeycloakService keycloakService;

    private KcUserResponseDTO createKeycloakUser(String username, String email) {
        // TODO: create keycloak user

        return new KcUserResponseDTO();
    }

    @Test
    void createKeycloakUser_shouldReturnCreated_whenRequestIsValid() {

    }

    @Test
    void createKeycloakUser_shouldReturnConflict_whenUsernameAlreadyExists() {

    }

    @Test
    void createKeycloakUser_shouldReturnConflict_whenEmailAlreadyExists() {

    }

    @Test
    void createKeycloakUser_shouldReturnBadRequest_whenCannotSatisfyIdentityProviderRequirements() {

    }

    @Test
    void createKeycloakUser_shouldReturnBadGateway_whenIdentityProviderRejectUserRegistration() {

    }

    @Test
    void createKeycloakUser_shouldReturnServiceUnavailable_whenIdentityProviderIsNotAvailable() {

    }

    @Test
    void createKeycloakUser_shouldReturnServiceUnavailable_whenIdentityProviderIsCreatingUser() {

    }

}
