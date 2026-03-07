package com.smart.dto;

public class AuthReq {

    private String username;
    private String password;

    // Default Constructor
    public AuthReq() {
    }

    // Parameterized Constructor
    public AuthReq(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters and Setters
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
}