package com.jobportal.desktop.user.repository.impl;

import com.jobportal.desktop.data.JobApplicationDataSource;
import com.jobportal.desktop.data.JobDataSource;
import com.jobportal.desktop.data.SavedJobDataSource;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.JobFilters;
import com.jobportal.desktop.user.repository.JobSeekerRepository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class InMemoryJobSeekerRepository implements JobSeekerRepository {
    private final JobDataSource jobDataSource;
    private final SavedJobDataSource savedJobDataSource;
    private final JobApplicationDataSource jobApplicationDataSource;


    public InMemoryJobSeekerRepository(JobDataSource jobDataSource, SavedJobDataSource savedJobDataSource, JobApplicationDataSource jobApplicationDataSource) {
        this.jobDataSource = jobDataSource;
        this.savedJobDataSource = savedJobDataSource;
        this.jobApplicationDataSource = jobApplicationDataSource;
    }

    @Override
    public void loadSavedJobs(User user) {
        user.getSavedJobs().addAll(savedJobDataSource.findByUserId(user.getId()));
    }

    @Override
    public JobApplication findApplication(User user, Job job) {
        for (JobApplication application : jobApplicationDataSource.findByUserId(user.getId())) {
            if (application.getJob() != null && application.getJob().getId().equals(job.getId())) {
                return application;
            }
        }
        return null;
    }

    @Override
    public JobApplication apply(User user, Job job, String coverLetter) {
        JobApplication application = new JobApplication();
        application.setUser(user);
        application.setJob(job);
        application.setAppliedAt(Instant.now());
        application.setStatus(JobApplicationStatus.PENDING.name());
        application.setCoverLetter(coverLetter);
        application.setCreatedAt(Instant.now());
        application.setCreatedBy(user.getEmail());
        jobApplicationDataSource.save(application);

        job.setApplicationsCount(job.getApplicationsCount() + 1);
        return application;
    }

    @Override
    public boolean isSaved(User user, Job job) {
        return user.getSavedJobs().contains(job);   // HashSet lookup
    }

    @Override
    public List<Job> findJobs(String keyword) {
        String q = keyword.trim().toLowerCase();
        List<Job> result = new ArrayList<>();
        for (Job job : jobDataSource.findAll()) {
            if (!"ACTIVE".equals(job.getStatus())) continue;

            boolean titleMatches = job.getTitle().toLowerCase().contains(q);
            boolean companyMatches = job.getCompany() != null
                    && job.getCompany().getName().toLowerCase().contains(q);
            if (titleMatches || companyMatches) result.add(job);
        }
        return result;
    }

    @Override
    public List<Job> findFeaturedJobs(String keyword) {
        String q = keyword.trim().toLowerCase();
        List<Job> result = new ArrayList<>();
        for (Job job : jobDataSource.findAll()) {
            if (!"ACTIVE".equals(job.getStatus())) continue;

            boolean titleMatches = job.getTitle().toLowerCase().contains(q);
            boolean companyMatches = job.getCompany() != null
                    && job.getCompany().getName().toLowerCase().contains(q);

            if (job.getFeatured() && (titleMatches || companyMatches)) result.add(job);
        }
        return result;
    }

    @Override
    public List<Job> searchJobs(JobFilters filters) {
        String q = filters.getKeyword().trim().toLowerCase();
        List<Job> result = new ArrayList<>();
        for (Job job : jobDataSource.findAll()) {
            if (!"ACTIVE".equals(job.getStatus())) continue;
            boolean titleMatches = job.getTitle().toLowerCase().contains(q);
            boolean companyMatches = job.getCompany() != null
                    && job.getCompany().getName().toLowerCase().contains(q);
            if (!titleMatches && !companyMatches) continue;

            if (!matches(filters.getLocation(), job.getLocation())) continue;
            if (!matches(filters.getCategory(), job.getCategory())) continue;
            if (!matches(filters.getJobType(), job.getJobType())) continue;
            if (!matches(filters.getWorkType(), job.getWorkType())) continue;
            if (!matches(filters.getExperienceLevel(), job.getExperienceLevel())) continue;

            result.add(job);
        }
        // Sorting, newest first
        result.sort((a, b) -> b.getPostedDate().compareTo(a.getPostedDate()));
        return result;
    }

    // null filter = "any"
    private boolean matches(String wanted, String actual) {
        return wanted == null || wanted.equals(actual);
    }

    @Override
    public void toggleSaved(User user, Job job) {
        if (user.getSavedJobs().remove(job)) {
            savedJobDataSource.remove(user.getId(), job.getId());
        } else {
            user.getSavedJobs().add(job);
            savedJobDataSource.save(user.getId(), job.getId());
        }
    }
}