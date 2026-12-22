package com.va4815.stockflow.module.authentication.controller;

import com.va4815.stockflow.module.authentication.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

@WebMvcTest(controllers = AuthController.class)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AuthService authService;

    // ---------- POST /register ----------

    @Test
    void register_shouldReturnCreated_whenRequestIsValid() {
        // keycloak user creation

        // user account creation

        // send email

    }

    @Test
    void register_shouldReturnBadRequest_whenEmailFormatInvalid() {

    }

    @Test
    void register_shouldReturnConflict_whenUsernameAlreadyExists() {

    }

    @Test
    void register_shouldReturnConflict_whenEmailAlreadyExists() {

    }

    @Test
    void register_shouldReturnServiceUnavailable_whenIdentityProviderFails() {

    }

}
