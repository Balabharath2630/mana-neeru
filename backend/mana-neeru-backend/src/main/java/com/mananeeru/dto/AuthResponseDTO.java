package com.mananeeru.dto;

import java.util.UUID;
import java.time.Instant;

public class AuthResponseDTO {

    private UUID id;
    private String fullName;
    private String mobileNumber;
    private String village;
    private Instant createdAt;
    private String accessToken;
    private String tokenType;

    public AuthResponseDTO(
            UUID id,
            String fullName,
            String mobileNumber,
            String village,
            Instant createdAt,
            String accessToken,
            String tokenType) {

        this.id = id;
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
        this.village = village;
        this.createdAt = createdAt;
        this.accessToken = accessToken;
        this.tokenType = tokenType;
    }

    public UUID getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getVillage() {
        return village;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }
}