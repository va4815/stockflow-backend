package com.va4815.stockflow.module.authentication.service;

import com.va4815.stockflow.exception.KeycloakException;
import com.va4815.stockflow.exception.base.ErrorCode;
import com.va4815.stockflow.module.authentication.dto.response.KcUserResponseDTO;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;

@Service
public class KeycloakService {
    private static final Logger logger = LoggerFactory.getLogger(KeycloakService.class);

    private final Keycloak keycloakClient;
    private final String kcRealm;
    private final String stockflowUserDefaultPwd;

    public KeycloakService(
            Keycloak keycloakClient,
            @Value("${KC_REALM}") String realm,
            @Value("${STOCKFLOW_USER_DEFAULT_PASSWORD}") String stockflowUserDefaultPwd
    ) {
        this.keycloakClient = keycloakClient;
        this.kcRealm = realm;
        this.stockflowUserDefaultPwd = stockflowUserDefaultPwd;
    }

    public KcUserResponseDTO createKeycloakUser(String username, String email) {

        UserRepresentation user = new UserRepresentation();
        user.setUsername(username);
        user.setEmail(email);
        user.setEmailVerified(false);
        user.setEnabled(true);

        CredentialRepresentation passwordCredential = new CredentialRepresentation();
        passwordCredential.setType(CredentialRepresentation.PASSWORD);
        passwordCredential.setValue(stockflowUserDefaultPwd);
        passwordCredential.setTemporary(false);
        user.setCredentials(List.of(passwordCredential));

        if (kcRealm == null) {
            logger.error("Keycloak realm is null");
            throw new KeycloakException(ErrorCode.SERVICE_UNAVAILABLE, "The Identity Provider is temporarily unavailable");
        }

        try (Response response = keycloakClient.realm(kcRealm).users().create(user)) {
            switch (response.getStatus()) {
                case 201 -> {
                    String kcUserId = getKcUserIdFromResponse(response);
                    return new KcUserResponseDTO(kcUserId, username, email, true, false);
                }
                case 400 -> {
                    logger.error("Registration details do not fit the identity provider requirements");
                    throw new KeycloakException(ErrorCode.BAD_REQUEST, "Registration details do not fit the identity provider requirements");
                }
                case 409 -> {
                    throw new KeycloakException(ErrorCode.CONFLICT, "The username or email already exists");
                }
                case 503 -> {
                    logger.error("Keycloak responded with 503 while creating a user");
                    throw new KeycloakException(ErrorCode.SERVICE_UNAVAILABLE, "The Identity Provider is temporarily unavailable");
                }
                default -> {
                    logger.error("Keycloak user creation failed, status: {}", response.getStatus());
                    throw new KeycloakException(ErrorCode.BAD_GATEWAY, "The Identity Provider rejected the registration request");
                }
            }
        } catch (ProcessingException e) {
            logger.error("Keycloak is unavailable while creating a user. error: ", e);
            throw new KeycloakException(ErrorCode.SERVICE_UNAVAILABLE, "The Identity Provider is temporarily unavailable");
        } catch (WebApplicationException e) {
            int status = 0;
            if (e.getResponse() != null) {
                status = e.getResponse().getStatus();
            }
            logger.error("Keycloak user creation failed, status: {} ", status, e);
            throw new KeycloakException(ErrorCode.BAD_GATEWAY, "The Identity Provider rejected the registration request");
        }

    }

    private String getKcUserIdFromResponse(Response response) {
        URI location = response.getLocation();
        if (location == null || location.getPath() == null) {
            logger.error("Keycloak user creation response did not include a Location header");
            throw new KeycloakException(
                    ErrorCode.BAD_GATEWAY,
                    "The Identity Provider returned an invalid registration response"
            );
        }

        String path = location.getPath();
        String kcUserId = path.substring(path.lastIndexOf('/') + 1);
        if (kcUserId.isBlank()) {
            logger.error("Keycloak user creation response included an invalid Location header");
            throw new KeycloakException(
                    ErrorCode.BAD_GATEWAY,
                    "The Identity Provider returned an invalid registration response"
            );
        }
        return kcUserId;
    }

}
