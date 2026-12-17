package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.JobApplicationDataSource;
import com.jobportal.desktop.data.JobDataSource;
import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class JobApplicationDataSourceInMemoryImplementation implements JobApplicationDataSource {
    private final UserDataSource userDataSource;
    private final ProfileDataSource profileDataSource;
    private final JobDataSource jobDataSource;
    private final List<JobApplication> applications = new ArrayList<>();

    public JobApplicationDataSourceInMemoryImplementation(UserDataSource userDataSource, ProfileDataSource profileDataSource, JobDataSource jobDataSource) {
        this.userDataSource = userDataSource;
        this.profileDataSource = profileDataSource;
        this.jobDataSource = jobDataSource;
        applications.add(application(1L, 3L, 1L, "2026-02-10T10:00:00Z", "IN_REVIEW", "I have four years of Java and Spring Boot experience and would love to contribute to TechCorp.", "Reviewed by the engineering team."));
        applications.add(application(2L, 3L, 2L, "2026-02-12T14:30:00Z", "PENDING", "I have built several React dashboards and enjoy working on accessible frontends.", null));
        applications.add(application(3L, 4L, 1L, "2026-02-14T09:15:00Z", "INTERVIEW", "My background in Java services and clean APIs matches this role well.", "Technical interview scheduled."));
        applications.add(application(4L, 4L, 10L, "2026-02-18T16:45:00Z", "HIRED", "I specialize in design research for collaborative products.", "Offer accepted."));
        applications.add(application(5L, 3L, 6L, "2026-02-20T11:20:00Z", "REJECTED", "I am interested in transitioning into large-scale data engineering.", "Not enough experience with Spark."));
    }

    @Override
    public List<JobApplication> findAll() {
        return new ArrayList<>(applications);
    }

    @Override
    public Optional<JobApplication> findById(Long id) {
        for (JobApplication application : applications) {
            if (application.getId().equals(id)) {
                return Optional.of(application);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<JobApplication> findByJobId(Long jobId) {
        List<JobApplication> result = new ArrayList<>();
        for (JobApplication application : applications) {
            if (application.getJob() != null && application.getJob().getId().equals(jobId)) {
                result.add(application);
            }
        }
        return result;
    }

    @Override
    public List<JobApplication> findByUserId(Long userId) {
        List<JobApplication> result = new ArrayList<>();
        for (JobApplication application : applications) {
            if (application.getUser() != null && application.getUser().getId().equals(userId)) {
                result.add(application);
            }
        }
        return result;
    }

    @Override
    public boolean existsByUserIdAndJobId(Long userId, Long jobId) {
        for (JobApplication application : applications) {
            if (application.getUser() != null
                    && application.getJob() != null
                    && application.getUser().getId().equals(userId)
                    && application.getJob().getId().equals(jobId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public JobApplication save(JobApplication application) {
        if (application.getId() == null) {
            long nextId = 1;
            for (JobApplication existing : applications) {
                if (existing.getId() >= nextId) {
                    nextId = existing.getId() + 1;
                }
            }
            application.setId(nextId);
        }
        applications.add(application);
        return application;
    }

    @Override
    public Optional<JobApplication> updateStatus(Long applicationId, JobApplicationStatus status, String notes) {
        Optional<JobApplication> result = findById(applicationId);
        if (result.isPresent()) {
            JobApplication application = result.get();
            application.setStatus(status.name());
            if (notes != null) {
                application.setNotes(notes);
            }
        }
        return result;
    }

    @Override
    public boolean removeByUserIdAndJobId(Long userId, Long jobId) {
        boolean removed = false;
        for (int i = applications.size() - 1; i >= 0; i--) {
            JobApplication application = applications.get(i);
            if (application.getUser() != null
                    && application.getJob() != null
                    && application.getUser().getId().equals(userId)
                    && application.getJob().getId().equals(jobId)) {
                applications.remove(i);
                removed = true;
            }
        }
        return removed;
    }

    private JobApplication application(long id, long userId, long jobId, String appliedAt, String status, String coverLetter, String notes) {
        User user = userDataSource.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + userId));

        Profile profile = profileDataSource.findByUserId(userId)
                .orElseThrow(() -> new NoSuchElementException("Profile not found for user: " + userId));
        profile.setUser(user);
        user.setProfile(profile);

        Job job = jobDataSource.findById(jobId)
                .orElseThrow(() -> new NoSuchElementException("Job not found: " + jobId));

        JobApplication application = new JobApplication();
        application.setId(id);
        application.setUser(user);
        application.setJob(job);
        application.setAppliedAt(Instant.parse(appliedAt));
        application.setStatus(status);
        application.setCoverLetter(coverLetter);
        application.setNotes(notes);
        application.setCreatedAt(Instant.parse(appliedAt));
        // change this
        application.setCreatedBy("SYSTEM");
        return application;
    }
}
