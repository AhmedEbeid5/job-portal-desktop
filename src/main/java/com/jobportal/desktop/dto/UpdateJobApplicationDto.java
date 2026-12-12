package com.jobportal.desktop.dto;

import com.jobportal.desktop.models.JobApplicationStatus;

public class UpdateJobApplicationDto {
    private Long applicationId;
    private JobApplicationStatus status;
    private String notes;

    public UpdateJobApplicationDto() {
    }

    public UpdateJobApplicationDto(Long applicationId, JobApplicationStatus status, String notes) {
        this.applicationId = applicationId;
        this.status = status;
        this.notes = notes;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public JobApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(JobApplicationStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
