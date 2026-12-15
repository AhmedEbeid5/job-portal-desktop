package com.jobportal.desktop.data;

import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;

import java.util.List;
import java.util.Optional;

public interface JobApplicationDataSource {
    List<JobApplication> findAll();

    Optional<JobApplication> findById(Long id);

    List<JobApplication> findByJobId(Long jobId);

    List<JobApplication> findByUserId(Long userId);

    boolean existsByUserIdAndJobId(Long userId, Long jobId);

    JobApplication save(JobApplication application);

    Optional<JobApplication> updateStatus(Long applicationId, JobApplicationStatus status, String notes);

    boolean removeByUserIdAndJobId(Long userId, Long jobId);
}
