package com.va4815.stockflow.module.authentication.service;

import com.va4815.stockflow.module.authentication.dto.response.KcUserResponseDTO;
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

}
