package com.jobportal.desktop.data;

import com.jobportal.desktop.dto.JobDto;

import java.util.List;
import java.util.Optional;

public interface JobDataSource {
    List<JobDto> findAll();

    Optional<JobDto> findById(Long id);

    List<JobDto> findByCompanyId(Long companyId);

    List<JobDto> findActiveByCompanyId(Long companyId);

    List<JobDto> findEmployerJobs(Long companyId);

    List<JobDto> searchByTitle(String title);

    List<JobDto> searchByCompanyName(String companyName);

    List<JobDto> search(String title, String companyName, String location, String category, String jobType, String workType, String experienceLevel, Boolean remote, String status);

    JobDto save(JobDto job);

    Optional<JobDto> updateStatus(Long jobId, String status);

    boolean deleteById(Long jobId);
}
