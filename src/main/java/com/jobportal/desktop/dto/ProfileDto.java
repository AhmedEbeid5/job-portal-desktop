package com.jobportal.desktop.dto;

import java.time.Instant;

public class ProfileDto {
    private Long id;
    private Long userId;
    private String jobTitle;
    private String location;
    private String experienceLevel;
    private String professionalBio;
    private String portfolioWebsite;
    private byte[] profilePicture;
    private String profilePictureName;
    private String profilePictureType;
    private byte[] resume;
    private String resumeName;
    private String resumeType;
    private Instant createdAt;
    private Instant updatedAt;

    public ProfileDto() {
    }

    public ProfileDto(Long id, Long userId, String jobTitle, String location, String experienceLevel, String professionalBio, String portfolioWebsite, byte[] profilePicture, String profilePictureName, String profilePictureType, byte[] resume, String resumeName, String resumeType, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.jobTitle = jobTitle;
        this.location = location;
        this.experienceLevel = experienceLevel;
        this.professionalBio = professionalBio;
        this.portfolioWebsite = portfolioWebsite;
        this.profilePicture = profilePicture;
        this.profilePictureName = profilePictureName;
        this.profilePictureType = profilePictureType;
        this.resume = resume;
        this.resumeName = resumeName;
        this.resumeType = resumeType;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getExperienceLevel() {
        return experienceLevel;
    }

    public void setExperienceLevel(String experienceLevel) {
        this.experienceLevel = experienceLevel;
    }

    public String getProfessionalBio() {
        return professionalBio;
    }

    public void setProfessionalBio(String professionalBio) {
        this.professionalBio = professionalBio;
    }

    public String getPortfolioWebsite() {
        return portfolioWebsite;
    }

    public void setPortfolioWebsite(String portfolioWebsite) {
        this.portfolioWebsite = portfolioWebsite;
    }

    public byte[] getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(byte[] profilePicture) {
        this.profilePicture = profilePicture;
    }

    public String getProfilePictureName() {
        return profilePictureName;
    }

    public void setProfilePictureName(String profilePictureName) {
        this.profilePictureName = profilePictureName;
    }

    public String getProfilePictureType() {
        return profilePictureType;
    }

    public void setProfilePictureType(String profilePictureType) {
        this.profilePictureType = profilePictureType;
    }

    public byte[] getResume() {
        return resume;
    }

    public void setResume(byte[] resume) {
        this.resume = resume;
    }

    public String getResumeName() {
        return resumeName;
    }

    public void setResumeName(String resumeName) {
        this.resumeName = resumeName;
    }

    public String getResumeType() {
        return resumeType;
    }

    public void setResumeType(String resumeType) {
        this.resumeType = resumeType;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
