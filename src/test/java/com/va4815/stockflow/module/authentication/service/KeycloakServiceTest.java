package com.va4815.stockflow.module.authentication.service;

import com.va4815.stockflow.exception.KeycloakException;
import com.va4815.stockflow.exception.base.ErrorCode;
import com.va4815.stockflow.module.authentication.dto.response.KcUserResponseDTO;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URI;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class KeycloakServiceTest {
    private static final String REALM = "stockflow";
    private static final String STOCKFLOW_USER_DEFAULT_PASSWORD = "defaultPassword";

    private String username;
    private String email;

    @Mock
    private Keycloak keycloakClient;

    @Mock
    private RealmResource realmResource;

    @Mock
    private UsersResource usersResource;

    @InjectMocks
    private KeycloakService keycloakService;

    @BeforeEach
    void setup() {
        username = "Tester";
        email = "tester@example.com";

        keycloakService = new KeycloakService(keycloakClient, REALM, STOCKFLOW_USER_DEFAULT_PASSWORD);
    }

    private KcUserResponseDTO createKeycloakUser(String kcUserId, String username, String email) {
        KcUserResponseDTO user = new KcUserResponseDTO();
        user.setKcUserId(kcUserId);
        user.setUsername(username);
        user.setEmail(email);
        user.setEnabled(true);
        user.setEmailVerified(false);

        return user;
    }

    @Test
    void createKeycloakUser_shouldReturnCreated_whenRequestIsValid() {
        String kcUserId = "3f0c1a42-6a0e-4b58-9a43-0d6a3f5b1c23";

        URI location = URI.create("http://localhost/admin/realms/" + REALM + "/users/" + kcUserId);

        KcUserResponseDTO savedUser = createKeycloakUser(kcUserId, username, email);

        when(keycloakClient.realm(REALM)).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
        when(usersResource.create(any(UserRepresentation.class))).thenReturn(Response.created(location).build());

        KcUserResponseDTO result = keycloakService.createKeycloakUser(username, email);

        assertEquals(savedUser.getKcUserId(), result.getKcUserId());
        assertEquals(savedUser.getUsername(), result.getUsername());
        assertEquals(savedUser.getEmail(), result.getEmail());
        assertEquals(savedUser.isEnabled(), result.isEnabled());
        assertEquals(savedUser.isEmailVerified(), result.isEmailVerified());

        // keycloak
        ArgumentCaptor<UserRepresentation> captor = ArgumentCaptor.forClass(UserRepresentation.class);
        verify(usersResource).create(captor.capture());
        UserRepresentation sent = captor.getValue();
        assertEquals(username, sent.getUsername());
        assertEquals(email, sent.getEmail());
        assertTrue(sent.isEnabled());
        assertFalse(sent.isEmailVerified());

        assertEquals(1, sent.getCredentials().size());
        CredentialRepresentation credential = sent.getCredentials().get(0);
        assertEquals(CredentialRepresentation.PASSWORD, credential.getType());
        assertEquals(STOCKFLOW_USER_DEFAULT_PASSWORD, credential.getValue());
        assertFalse(credential.isTemporary());

    }

    @Test
    void createKeycloakUser_shouldReturnConflict_whenUsernameAlreadyExists() {

        when(keycloakClient.realm(REALM)).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
        when(usersResource.create(any(UserRepresentation.class)))
                .thenReturn(Response.status(Response.Status.CONFLICT).build());

        KeycloakException exception = assertThrows(
                KeycloakException.class,
                () -> keycloakService.createKeycloakUser(username, email)
        );

        assertEquals(ErrorCode.CONFLICT, exception.getErrorCode());
        assertEquals("The username or email already exists", exception.getMessage());
        verify(usersResource).create(any(UserRepresentation.class));

    }

    @Test
    void createKeycloakUser_shouldReturnConflict_whenEmailAlreadyExists() {

        when(keycloakClient.realm(REALM)).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
        when(usersResource.create(any(UserRepresentation.class)))
                .thenReturn(Response.status(Response.Status.CONFLICT).build());

        KeycloakException exception = assertThrows(
                KeycloakException.class,
                () -> keycloakService.createKeycloakUser(username, email)
        );

        assertEquals(ErrorCode.CONFLICT, exception.getErrorCode());
        assertEquals("The username or email already exists", exception.getMessage());
        verify(usersResource).create(any(UserRepresentation.class));
    }

    @Test
    void createKeycloakUser_shouldReturnBadRequest_whenCannotSatisfyIdentityProviderRequirements() {

        when(keycloakClient.realm(REALM)).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
        when(usersResource.create(any(UserRepresentation.class)))
                .thenReturn(Response.status(Response.Status.BAD_REQUEST).build());

        KeycloakException exception = assertThrows(
                KeycloakException.class,
                () -> keycloakService.createKeycloakUser(username, email)
        );

        assertEquals(ErrorCode.BAD_REQUEST, exception.getErrorCode());
        assertEquals("Registration details do not fit the identity provider requirements", exception.getMessage());
        verify(usersResource).create(any(UserRepresentation.class));

    }

    @Test
    void createKeycloakUser_shouldReturnBadGateway_whenIdentityProviderRejectUserRegistration() {
        when(keycloakClient.realm(REALM)).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
        when(usersResource.create(any(UserRepresentation.class)))
                .thenReturn(Response.status(Response.Status.UNAUTHORIZED).build());

        KeycloakException exception = assertThrows(
                KeycloakException.class,
                () -> keycloakService.createKeycloakUser(username, email)
        );

        assertEquals(ErrorCode.BAD_GATEWAY, exception.getErrorCode());
        assertEquals("The Identity Provider rejected the registration request", exception.getMessage());
        verify(usersResource).create(any(UserRepresentation.class));
    }

    @Test
    void createKeycloakUser_shouldReturnServiceUnavailable_whenIdentityProviderIsNotAvailable() {
        when(keycloakClient.realm(REALM)).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
        when(usersResource.create(any(UserRepresentation.class)))
                .thenThrow(new ProcessingException(new ConnectException("Connection refused")));

        KeycloakException exception = assertThrows(
                KeycloakException.class,
                () -> keycloakService.createKeycloakUser(username, email)
        );

        assertEquals(ErrorCode.SERVICE_UNAVAILABLE, exception.getErrorCode());
        assertEquals("The Identity Provider is temporarily unavailable", exception.getMessage());

    }

    @Test
    void createKeycloakUser_shouldReturnServiceUnavailable_whenIdentityProviderIsCreatingUser() {
        when(keycloakClient.realm(REALM)).thenReturn(realmResource);
        when(realmResource.users()).thenReturn(usersResource);
        when(usersResource.create(any(UserRepresentation.class)))
                .thenThrow(new ProcessingException(new SocketTimeoutException("time out")));

        KeycloakException exception = assertThrows(
                KeycloakException.class,
                () -> keycloakService.createKeycloakUser(username, email)
        );

        assertEquals(ErrorCode.SERVICE_UNAVAILABLE, exception.getErrorCode());
        assertEquals("The Identity Provider is temporarily unavailable", exception.getMessage());

    }

}
