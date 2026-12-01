package com.va4815.stockflow.module.authentication.service;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {

    @InjectMocks
    private AuthService authService;

    @Nested
    class Register {

        // success case

        @Test
        void register_whenRequestValid_thenCreatesUserInKeycloak() {

        }

        @Test
        void register_whenRequestValid_thenSetsNonTemporaryPasswordInKeycloak() {

        }

        @Test
        void register_whenRequestValid_thenSavesUserAccountWithKcId() {

        }

        @Test
        void register_whenRequestValid_thenAssignsRequestedRoleLocally() {

        }

        @Test
        void register_whenRequestValid_thenMarksPasswordChangeRequired() {

        }

        @Test
        void register_whenRequestValid_thenCreatesDefaultUserSetting() {

        }

        @Test
        void register_whenRequestValid_thenSetsCreatedByToCaller() {

        }

        @Test
        void register_whenRequestValid_thenReturnsCreatedAccount() {

        }

        @Test
        void register_whenRequestValid_thenClosesKeycloakClient() {

        }

        // role creation case

        @Test
        void register_whenPlatformOwnerCreatesMerchantOwner_thenSucceeds() {

        }

        @Test
        void register_whenMerchantOwnerCreatesManager_thenSucceeds() {

        }

        @Test
        void register_whenMerchantOwnerCreatesStaff_thenSucceeds() {

        }

        @Test
        void register_whenMerchantOwnerCreatesPlatformOwner_thenThrowsRoleAssignmentNotAllowedException() {

        }

        @Test
        void register_whenMerchantOwnerCreatesMerchantOwner_thenThrowsRoleAssignmentNotAllowedException() {

        }

        @Test
        void register_whenMerchantOwnerCreatesUserForOtherMerchant_thenThrowsAccessDeniedException() {

        }

        @Test
        void register_whenRequestedRoleNotFound_thenThrowsRoleNotFoundException() {

        }

        //

        @Test
        void register_whenUsernameHasUppercase_thenStoresLowercase() {
            // Keycloak lowercases usernames
        }

        @Test
        void register_whenEmailHasWhitespaceOrUppercase_thenNormalisesEmail() {

        }

        // duplicate case

        @Test
        void register_whenUsernameExists_thenThrowsAccountAlreadyExistsException() {

        }

        @Test
        void register_whenEmailExists_thenThrowsAccountAlreadyExistsException() {

        }

        @Test
        void register_whenDuplicateFoundLocally_thenThrowsAccountAlreadyExistsException() {

        }

        @Test
        void register_whenKeycloakReturnsConflict_thenThrowsAccountAlreadyExistsException() {

        }

        // identity provider failures

        @Test
        void register_whenPasswordViolatesPolicy_thenThrowsPasswordPolicyException() {

        }

        @Test
        void register_whenIdentityProviderUnavailable_thenThrowsIdentityProviderUnavailableException() {

        }

        @Test
        void register_whenIdentityProviderFails_thenDoesNotSaveUserAccount() {

        }

        // local save failures

        @Test
        void register_whenLocalSaveFails_thenDeletesKeycloakUser() {

        }

        @Test
        void register_whenLocalSaveFails_thenRethrowsOriginalException() {

        }

    }


}
