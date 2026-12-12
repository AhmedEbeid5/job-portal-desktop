package com.jobportal.desktop.data;

import com.jobportal.desktop.models.Job;

import java.util.List;
import java.util.Optional;

public interface JobDataSource {
    List<Job> findAll();

    Optional<Job> findById(Long id);

    List<Job> findByCompanyId(Long companyId);

    List<Job> findActiveByCompanyId(Long companyId);

    List<Job> findEmployerJobs(Long companyId);

    List<Job> searchByTitle(String title);

    List<Job> searchByCompanyName(String companyName);

    List<Job> search(String title, String companyName, String location, String category, String jobType, String workType, String experienceLevel, Boolean remote, String status);

    Job save(Job job);

    Optional<Job> updateStatus(Long jobId, String status);

    boolean deleteById(Long jobId);
}
