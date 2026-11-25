package com.jobportal.desktop.dto;

import java.time.Instant;

public class ContactResponseDto {
    private Long id;
    private String name;
    private String userType;
    private String subject;
    private String message;
    private String status;
    private Instant createdAt;
    private String email;

    public ContactResponseDto() {
    }

    public ContactResponseDto(Long id, String name, String userType, String subject, String message, String status, Instant createdAt, String email) {
        this.id = id;
        this.name = name;
        this.userType = userType;
        this.subject = subject;
        this.message = message;
        this.status = status;
        this.createdAt = createdAt;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
