package com.dawan.medical_api.dto;

public class MeResponse {
    private Long id;
    private String username;
    private java.util.List<String> roles;

    public MeResponse() {}

    public MeResponse(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    public MeResponse(Long id, String username, java.util.List<String> roles) {
        this.id = id;
        this.username = username;
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public java.util.List<String> getRoles() {
        return roles;
    }

    public void setRoles(java.util.List<String> roles) {
        this.roles = roles;
    }
}
