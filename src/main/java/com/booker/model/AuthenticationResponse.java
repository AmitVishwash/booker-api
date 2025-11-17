package com.booker.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthenticationResponse {
    private String token;
    private String reason;

    public AuthenticationResponse() {
        // No-args constructor required for JSON deserialization
    }


    public AuthenticationResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
    public String getReason() {
        return reason;
    }
}
