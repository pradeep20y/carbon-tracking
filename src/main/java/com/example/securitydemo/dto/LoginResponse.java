package com.example.securitydemo.dto;

public class LoginResponse {

    private String jwtToken;
    private String email;
    private String name;
    private String role;

    public LoginResponse(String jwtToken, String email, String name, String role) {
        this.jwtToken = jwtToken;
        this.email = email;
        this.name = name;
        this.role = role;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }
}
