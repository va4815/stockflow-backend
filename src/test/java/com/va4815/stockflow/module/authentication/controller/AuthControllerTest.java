package com.va4815.stockflow.module.authentication.controller;

import com.va4815.stockflow.exception.base.BaseGlobalException;
import com.va4815.stockflow.module.authentication.dto.request.UserRegistrationRequestDTO;
import com.va4815.stockflow.module.authentication.dto.response.UserResponseDTO;
import com.va4815.stockflow.module.authentication.service.AuthService;
import com.va4815.stockflow.module.authentication.service.KeycloakService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(controllers = AuthController.class)
public class AuthControllerTest {
    private static final String BASE_URL = "/api/v1/auth";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AuthService authService;

    private UserResponseDTO createUserResponse(
            Integer userAccountId, String username, String email, Boolean emailVerified) {
        UserResponseDTO user = new UserResponseDTO();
        user.setUserAccountId(userAccountId);
        user.setUsername(username);
        user.setEmail(email);
        user.setEmailVerified(emailVerified);

        return user;
    }

    // ---------- POST /register ----------

    @Test
    void register_shouldReturnCreated_whenRequestIsValid() throws Exception {
        UserRegistrationRequestDTO requestDTO = new UserRegistrationRequestDTO();
        requestDTO.setUsername("myuser");
        requestDTO.setEmail("myuser@example.com");

        when(authService.register(requestDTO)).thenReturn(
                createUserResponse(1, "myuser", "myuser@example.com", false)
        );

        mockMvc.perform(post(BASE_URL + "/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO))
        ).andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.userAccountId").value(1))
                .andExpect(jsonPath("$.username").value("myuser"))
                .andExpect(jsonPath("$.email").value("myuser@example.com"))
                .andExpect(jsonPath("$.emailVerified").value(false));

        verify(authService).register(requestDTO);
        verifyNoMoreInteractions(authService);

    }

    @Test
    void register_shouldReturnBadRequest_whenEmailFormatInvalid() throws Exception {
        UserRegistrationRequestDTO requestDTO = new UserRegistrationRequestDTO();
        requestDTO.setUsername("myuser");
        requestDTO.setEmail("invalidemailformat");

        mockMvc.perform(post(BASE_URL + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("BAD_REQUEST"))
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.message").value("email: must be a well-formed email address"));

        verifyNoInteractions(authService);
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
