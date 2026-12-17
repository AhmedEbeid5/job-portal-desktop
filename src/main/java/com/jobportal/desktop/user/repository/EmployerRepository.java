package com.jobportal.desktop.user.repository;

import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;
import com.jobportal.desktop.models.User;

import java.util.List;
import java.util.Optional;

public interface EmployerRepository {
    Optional<Company> getCurrentCompany(User employer);

    List<Job> getCompanyJobs(User employer);

    List<Job> getActiveJobs(User employer);

    List<Job> getDraftJobs(User employer);

    List<Job> getClosedJobs(User employer);

    Job saveDraft(User employer, Job draft);

    Optional<Job> findJobById(User employer, Long jobId);

    Optional<Job> updateJobStatus(User employer, Long jobId, String status);

    List<JobApplication> getApplicants(User employer, Job job);

    Optional<JobApplication> findApplicationById(User employer, Long applicationId);

    Optional<JobApplication> updateApplicantStatus(User employer, Long applicationId,
                                                   JobApplicationStatus status, String notes);
}
