package com.jobportal.desktop.dto;

import java.time.Instant;

public class JobApplicationDto {
    private Long id;
    private Long userId;
    private String userName;
    private String userEmail;
    private String userMobileNumber;
    private ProfileDto userProfile;
    private JobDto job;
    private Instant appliedAt;
    private String status;
    private String coverLetter;
    private String notes;

    public JobApplicationDto() {
    }

    public JobApplicationDto(Long id, Long userId, String userName, String userEmail, String userMobileNumber, ProfileDto userProfile, JobDto job, Instant appliedAt, String status, String coverLetter, String notes) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userMobileNumber = userMobileNumber;
        this.userProfile = userProfile;
        this.job = job;
        this.appliedAt = appliedAt;
        this.status = status;
        this.coverLetter = coverLetter;
        this.notes = notes;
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

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserMobileNumber() {
        return userMobileNumber;
    }

    public void setUserMobileNumber(String userMobileNumber) {
        this.userMobileNumber = userMobileNumber;
    }

    public ProfileDto getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(ProfileDto userProfile) {
        this.userProfile = userProfile;
    }

    public JobDto getJob() {
        return job;
    }

    public void setJob(JobDto job) {
        this.job = job;
    }

    public Instant getAppliedAt() {
        return appliedAt;
    }

    public void setAppliedAt(Instant appliedAt) {
        this.appliedAt = appliedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
