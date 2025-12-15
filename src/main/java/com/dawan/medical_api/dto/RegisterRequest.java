package com.dawan.medical_api.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class RegisterRequest {

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    private List<String> roles;

    public RegisterRequest() {}

    public RegisterRequest(String username, String password, List<String> roles) {
        this.username = username;
        this.password = password;
        this.roles = roles;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
