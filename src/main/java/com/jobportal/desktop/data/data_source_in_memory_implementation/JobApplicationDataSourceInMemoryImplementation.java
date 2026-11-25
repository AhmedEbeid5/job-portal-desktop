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
import java.util.Optional;
import java.util.stream.Collectors;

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
        return applications.stream()
                .filter(application -> application.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<JobApplicationDto> findByJobId(Long jobId) {
        return applications.stream()
                .filter(application -> application.getJob().getId().equals(jobId))
                .collect(Collectors.toList());
    }

    @Override
    public List<JobApplicationDto> findByUserId(Long userId) {
        return applications.stream()
                .filter(application -> application.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByUserIdAndJobId(Long userId, Long jobId) {
        return applications.stream()
                .anyMatch(application -> application.getUserId().equals(userId) && application.getJob().getId().equals(jobId));
    }

    @Override
    public JobApplicationDto save(JobApplicationDto application) {
        applications.add(application);
        return application;
    }

    @Override
    public Optional<JobApplicationDto> updateStatus(Long applicationId, JobApplicationStatus status, String notes) {
        Optional<JobApplicationDto> result = findById(applicationId);
        result.ifPresent(application -> {
            application.setStatus(status.name());
            if (notes != null) {
                application.setNotes(notes);
            }
        });
        return result;
    }

    @Override
    public boolean removeByUserIdAndJobId(Long userId, Long jobId) {
        return applications.removeIf(application -> application.getUserId().equals(userId) && application.getJob().getId().equals(jobId));
    }

    private JobApplicationDto application(long id, long userId, long jobId, String appliedAt, String status, String coverLetter, String notes) {
        UserDto user = userDataSource.findById(userId).orElseThrow();
        ProfileDto profile = profileDataSource.findByUserId(userId).orElseThrow();
        JobDto job = jobDataSource.findById(jobId).orElseThrow();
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
