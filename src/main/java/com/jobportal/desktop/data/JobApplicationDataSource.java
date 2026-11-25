package com.jobportal.desktop.data;

import com.jobportal.desktop.dto.JobApplicationDto;
import com.jobportal.desktop.dto.JobApplicationStatus;

import java.util.List;
import java.util.Optional;

public interface JobApplicationDataSource {
    List<JobApplicationDto> findAll();

    Optional<JobApplicationDto> findById(Long id);

    List<JobApplicationDto> findByJobId(Long jobId);

    List<JobApplicationDto> findByUserId(Long userId);

    boolean existsByUserIdAndJobId(Long userId, Long jobId);

    JobApplicationDto save(JobApplicationDto application);

    Optional<JobApplicationDto> updateStatus(Long applicationId, JobApplicationStatus status, String notes);

    boolean removeByUserIdAndJobId(Long userId, Long jobId);
}
