package com.jobportal.desktop.user.repository.impl;

import com.jobportal.desktop.data.JobApplicationDataSource;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.user.repository.JobApplicationRepository;

import java.util.List;
import java.util.Optional;

public class InMemoryJobApplicationRepository implements JobApplicationRepository {

    private final JobApplicationDataSource applicationDataSource;

    public InMemoryJobApplicationRepository(JobApplicationDataSource applicationDataSource) {
        this.applicationDataSource = applicationDataSource;
    }

    @Override
    public List<JobApplication> findByUserId(Long userId) {
        return applicationDataSource.findByUserId(userId);
    }

    @Override
    public Optional<JobApplication> findById(Long id) {
        return applicationDataSource.findById(id);
    }

    @Override
    public boolean withdraw(Long userId, Long jobId) {
        // Remove the application record so it no longer appears for the signed-in user.
        return applicationDataSource.removeByUserIdAndJobId(userId, jobId);
    }
}
