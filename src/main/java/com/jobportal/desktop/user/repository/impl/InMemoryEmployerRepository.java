package com.jobportal.desktop.user.repository.impl;

import com.jobportal.desktop.data.CompanyDataSource;
import com.jobportal.desktop.data.JobApplicationDataSource;
import com.jobportal.desktop.data.JobDataSource;
import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.EmployerRepository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class InMemoryEmployerRepository implements EmployerRepository {
    private final CompanyDataSource companyDataSource;
    private final JobDataSource jobDataSource;
    private final JobApplicationDataSource jobApplicationDataSource;
    private final ProfileDataSource profileDataSource;

    public InMemoryEmployerRepository(CompanyDataSource companyDataSource,
                                      JobDataSource jobDataSource,
                                      JobApplicationDataSource jobApplicationDataSource,
                                      ProfileDataSource profileDataSource) {
        this.companyDataSource = companyDataSource;
        this.jobDataSource = jobDataSource;
        this.jobApplicationDataSource = jobApplicationDataSource;
        this.profileDataSource = profileDataSource;
    }

    @Override
    public Optional<Company> getCurrentCompany(User employer) {
        Long companyId = companyId(employer);
        if (companyId == null) {
            return Optional.empty();
        }
        Optional<Company> found = companyDataSource.findById(companyId);
        if (found.isPresent()) {
            return found;
        }
        return employer.getCompany() != null ? Optional.of(employer.getCompany()) : Optional.empty();
    }

    @Override
    public List<Job> getCompanyJobs(User employer) {
        Long companyId = companyId(employer);
        if (companyId == null) {
            return new ArrayList<>();
        }
        List<Job> jobs = jobDataSource.findEmployerJobs(companyId);
        refreshApplicantCounts(jobs);
        return jobs;
    }

    @Override
    public List<Job> getActiveJobs(User employer) {
        return filterByStatus(getCompanyJobs(employer), "ACTIVE");
    }

    @Override
    public List<Job> getDraftJobs(User employer) {
        return filterByStatus(getCompanyJobs(employer), "DRAFT");
    }

    @Override
    public List<Job> getClosedJobs(User employer) {
        return filterByStatus(getCompanyJobs(employer), "CLOSED");
    }

    @Override
    public Job saveDraft(User employer, Job draft) {
        Long companyId = companyId(employer);
        if (companyId == null || draft == null) {
            return null;
        }

        Optional<Company> found = getCurrentCompany(employer);
        if (!found.isPresent()) {
            return null;
        }

        draft.setId(nextJobId());
        draft.setCompany(found.get());
        draft.setStatus("DRAFT");
        draft.setApplicationsCount(0);
        if (draft.getPostedDate() == null) {
            draft.setPostedDate(Instant.now());
        }
        if (draft.getFeatured() == null) {
            draft.setFeatured(false);
        }
        if (draft.getUrgent() == null) {
            draft.setUrgent(false);
        }
        if (draft.getRemote() == null) {
            draft.setRemote(false);
        }
        if (draft.getSalaryCurrency() == null || draft.getSalaryCurrency().isBlank()) {
            draft.setSalaryCurrency("EGP");
        }
        if (draft.getSalaryPeriod() == null || draft.getSalaryPeriod().isBlank()) {
            draft.setSalaryPeriod("year");
        }
        return jobDataSource.save(draft);
    }

    @Override
    public Optional<Job> findJobById(User employer, Long jobId) {
        if (jobId == null) {
            return Optional.empty();
        }
        Optional<Job> found = jobDataSource.findById(jobId);
        if (found.isPresent() && belongsToCompany(employer, found.get())) {
            return found;
        }
        return Optional.empty();
    }

    @Override
    public Optional<Job> updateJobStatus(User employer, Long jobId, String status) {
        if (jobId == null || status == null || !isJobStatus(status)) {
            return Optional.empty();
        }
        Optional<Job> found = jobDataSource.findById(jobId);
        if (!found.isPresent() || !belongsToCompany(employer, found.get())) {
            return Optional.empty();
        }
        return jobDataSource.updateStatus(jobId, status.trim().toUpperCase(Locale.ROOT));
    }

    @Override
    public List<JobApplication> getApplicants(User employer, Job job) {
        if (!belongsToCompany(employer, job) || job.getId() == null) {
            return new ArrayList<>();
        }
        List<JobApplication> applications = jobApplicationDataSource.findByJobId(job.getId());
        attachProfiles(applications);
        applications.sort(Comparator.comparing(
                JobApplication::getAppliedAt,
                Comparator.nullsLast(Comparator.naturalOrder())
        ));
        job.setApplicationsCount(applications.size());
        return applications;
    }

    @Override
    public Optional<JobApplication> findApplicationById(User employer, Long applicationId) {
        if (applicationId == null) {
            return Optional.empty();
        }
        Optional<JobApplication> found = jobApplicationDataSource.findById(applicationId);
        if (!found.isPresent() || !belongsToCompany(employer, found.get().getJob())) {
            return Optional.empty();
        }
        attachProfile(found.get());
        return found;
    }

    @Override
    public Optional<JobApplication> updateApplicantStatus(User employer, Long applicationId,
                                                          JobApplicationStatus status, String notes) {
        if (applicationId == null || status == null) {
            return Optional.empty();
        }
        Optional<JobApplication> found = findApplicationById(employer, applicationId);
        if (!found.isPresent()) {
            return Optional.empty();
        }
        Optional<JobApplication> updated = jobApplicationDataSource.updateStatus(applicationId, status, notes);
        if (updated.isPresent()) {
            attachProfile(updated.get());
        }
        return updated;
    }

    private List<Job> filterByStatus(List<Job> jobs, String status) {
        List<Job> result = new ArrayList<>();
        for (Job job : jobs) {
            if (status.equalsIgnoreCase(job.getStatus())) {
                result.add(job);
            }
        }
        return result;
    }

    private void refreshApplicantCounts(List<Job> jobs) {
        for (Job job : jobs) {
            if (job.getId() != null) {
                job.setApplicationsCount(jobApplicationDataSource.findByJobId(job.getId()).size());
            }
        }
    }

    private void attachProfiles(List<JobApplication> applications) {
        for (JobApplication application : applications) {
            attachProfile(application);
        }
    }

    private void attachProfile(JobApplication application) {
        User user = application.getUser();
        if (user != null && user.getProfile() == null && user.getId() != null) {
            Optional<Profile> found = profileDataSource.findByUserId(user.getId());
            if (found.isPresent()) {
                user.setProfile(found.get());
            }
        }
    }

    private Long nextJobId() {
        long next = 1;
        for (Job job : jobDataSource.findAll()) {
            if (job.getId() != null && job.getId() >= next) {
                next = job.getId() + 1;
            }
        }
        return next;
    }

    private boolean isJobStatus(String status) {
        String normalized = status.trim().toUpperCase(Locale.ROOT);
        return "DRAFT".equals(normalized) || "ACTIVE".equals(normalized) || "CLOSED".equals(normalized);
    }

    private boolean belongsToCompany(User employer, Job job) {
        Long companyId = companyId(employer);
        return companyId != null
                && job != null
                && job.getCompany() != null
                && companyId.equals(job.getCompany().getId());
    }

    private Long companyId(User employer) {
        if (employer == null || employer.getCompany() == null || employer.getCompany().getId() == null) {
            return null;
        }
        return employer.getCompany().getId();
    }
}
