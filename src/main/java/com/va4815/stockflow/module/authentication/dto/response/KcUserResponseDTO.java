package com.va4815.stockflow.module.authentication.dto.response;

import java.util.ArrayList;
import java.util.List;

public class KcUserResponseDTO {
    private String kcUserId;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private Boolean enabled;
    private Boolean emailVerified;
    private List<String> requiredActions = new ArrayList<>();

    public KcUserResponseDTO(
            String kcUserId,
            String username,
            String email,
            Boolean enabled,
            Boolean emailVerified
    ) {
        this.kcUserId = kcUserId;
        this.username = username;
        this.email = email;
        this.enabled = enabled;
        this.emailVerified = emailVerified;
    }

    public KcUserResponseDTO() {
    }

    public String getKcUserId() {
        return kcUserId;
    }

    public void setKcUserId(String kcUserId) {
        this.kcUserId = kcUserId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public Boolean isEmailVerified() {
        return emailVerified;
    }

    public void setEmailVerified(Boolean emailVerified) {
        this.emailVerified = emailVerified;
    }

    public List<String> getRequiredActions() {
        return requiredActions;
    }

    public void setRequiredActions(List<String> requiredActions) {
        this.requiredActions = requiredActions;
    }
}
