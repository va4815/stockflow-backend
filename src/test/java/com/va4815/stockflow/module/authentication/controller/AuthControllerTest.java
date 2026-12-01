package com.va4815.stockflow.module.authentication.controller;

import com.va4815.stockflow.config.JwtAuthConverter;
import com.va4815.stockflow.config.SecurityConfiguration;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

@WebMvcTest(controllers = AuthController.class)
@Import({
        SecurityConfiguration.class,
        JwtAuthConverter.class
})
public class AuthControllerTest {

    private static final String BASE_URL = "/api/auth";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;



    @Nested
    class Register {

        // authentication
        @Test
        void register_whenNoToken_thenReturn401() {

        }

        @Test
        void register_whenTokenInvalid_thenReturn401() {

        }

        @Test
        void register_whenTokenExpired_thenReturn401() {

        }

        // authorisation
        @Test
        void register_whenCallerIsPlatformOwner_thenReturn201() {

        }

        @Test
        void register_whenCallerIsMerchantOwner_thenReturn201() {

        }

        @Test
        void register_whenCallerIsManager_thenReturn403() {

        }

        @Test
        void register_whenCallerIsStaff_thenReturn403() {

        }

        @Test
        void register_whenCallerHasNoRole_thenReturn403() {

        }

        // validation
        @Test
        void register_whenRequestBodyMissing_thenReturn400() {

        }

        @Test
        void register_whenJsonMalformed_thenReturn400() {

        }

        @Test
        void register_whenRequiredFieldBlank_thenReturn400() {

        }

        @Test
        void register_whenEmailFormatInvalid_thenReturn400() {

        }

        @Test
        void register_whenFieldExceedsMaxLength_thenReturn400() {

        }

        @Test
        void register_whenValidationFails_thenDoesNotCallService() {

        }

        // HTTP Status
        @Test
        void register_whenAccountAlreadyExists_thenReturn409() {

        }

        @Test
        void register_whenPasswordViolatesPolicy_thenReturn400() {

        }

        @Test
        void register_whenRoleAssignmentNotAllowed_thenReturn403() {

        }

        @Test
        void register_whenIdentityProviderUnavailable_thenReturn503() {

        }



    }

}
