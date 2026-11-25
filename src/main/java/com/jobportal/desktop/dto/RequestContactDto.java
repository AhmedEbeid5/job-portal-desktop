package com.jobportal.desktop.dto;

public class RequestContactDto {
    private String email;
    private String message;
    private String name;
    private String subject;
    private String userType;

    public RequestContactDto() {
    }

    public RequestContactDto(String email, String message, String name, String subject, String userType) {
        this.email = email;
        this.message = message;
        this.name = name;
        this.subject = subject;
        this.userType = userType;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }
}
