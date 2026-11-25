package com.jobportal.desktop.dto;

public class ApplyJobRequestDto {
    private Long jobId;
    private String coverLetter;

    public ApplyJobRequestDto() {
    }

    public ApplyJobRequestDto(Long jobId, String coverLetter) {
        this.jobId = jobId;
        this.coverLetter = coverLetter;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
}
