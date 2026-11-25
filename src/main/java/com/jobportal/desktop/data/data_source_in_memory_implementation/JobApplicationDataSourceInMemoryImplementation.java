package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.JobApplicationDataSource;
import com.jobportal.desktop.data.JobDataSource;
import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.dto.JobApplicationDto;
import com.jobportal.desktop.dto.JobApplicationStatus;
import com.jobportal.desktop.dto.JobDto;
import com.jobportal.desktop.dto.ProfileDto;
import com.jobportal.desktop.dto.UserDto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class JobApplicationDataSourceInMemoryImplementation implements JobApplicationDataSource {
    private final UserDataSource userDataSource;
    private final ProfileDataSource profileDataSource;
    private final JobDataSource jobDataSource;
    private final List<JobApplicationDto> applications = new ArrayList<>();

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
    public List<JobApplicationDto> findAll() {
        return new ArrayList<>(applications);
    }

    @Override
    public Optional<JobApplicationDto> findById(Long id) {
        for (JobApplicationDto application : applications) {
            if (application.getId().equals(id)) {
                return Optional.of(application);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<JobApplicationDto> findByJobId(Long jobId) {
        List<JobApplicationDto> result = new ArrayList<>();
        for (JobApplicationDto application : applications) {
            if (application.getJob().getId().equals(jobId)) {
                result.add(application);
            }
        }
        return result;
    }

    @Override
    public List<JobApplicationDto> findByUserId(Long userId) {
        List<JobApplicationDto> result = new ArrayList<>();
        for (JobApplicationDto application : applications) {
            if (application.getUserId().equals(userId)) {
                result.add(application);
            }
        }
        return result;
    }

    @Override
    public boolean existsByUserIdAndJobId(Long userId, Long jobId) {
        for (JobApplicationDto application : applications) {
            if (application.getUserId().equals(userId) && application.getJob().getId().equals(jobId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public JobApplicationDto save(JobApplicationDto application) {
        applications.add(application);
        return application;
    }

    @Override
    public Optional<JobApplicationDto> updateStatus(Long applicationId, JobApplicationStatus status, String notes) {
        Optional<JobApplicationDto> result = findById(applicationId);
        if (result.isPresent()) {
            JobApplicationDto application = result.get();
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
            JobApplicationDto application = applications.get(i);
            if (application.getUserId().equals(userId) && application.getJob().getId().equals(jobId)) {
                applications.remove(i);
                removed = true;
            }
        }
        return removed;
    }

    private JobApplicationDto application(long id, long userId, long jobId, String appliedAt, String status, String coverLetter, String notes) {
        Optional<UserDto> userResult = userDataSource.findById(userId);
        if (userResult.isEmpty()) {
            throw new NoSuchElementException("User not found: " + userId);
        }
        UserDto user = userResult.get();

        Optional<ProfileDto> profileResult = profileDataSource.findByUserId(userId);
        if (profileResult.isEmpty()) {
            throw new NoSuchElementException("Profile not found for user: " + userId);
        }
        ProfileDto profile = profileResult.get();

        Optional<JobDto> jobResult = jobDataSource.findById(jobId);
        if (jobResult.isEmpty()) {
            throw new NoSuchElementException("Job not found: " + jobId);
        }
        JobDto job = jobResult.get();
        return new JobApplicationDto(
                id,
                userId,
                user.getName(),
                user.getEmail(),
                user.getMobileNumber(),
                profile,
                job,
                Instant.parse(appliedAt),
                status,
                coverLetter,
                notes
        );
    }
}
