package com.jobportal.desktop.user.repository;

import com.jobportal.desktop.models.JobApplication;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository {
    List<JobApplication> findByUserId(Long userId);
    Optional<JobApplication> findById(Long id);
    boolean withdraw(Long userId, Long jobId);
}
