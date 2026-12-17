package com.mananeeru.dto;

import java.time.Instant;
import java.util.UUID;

public class ResidentResponseDTO {

    private UUID id;
    private String fullName;
    private String mobileNumber;
    private String village;
    private Instant createdAt;

    public ResidentResponseDTO(
            UUID id,
            String fullName,
            String mobileNumber,
            String village,
            Instant createdAt) {

        this.id = id;
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
        this.village = village;
        this.createdAt = createdAt;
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
}