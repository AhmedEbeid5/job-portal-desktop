package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.JobDataSource;
import com.jobportal.desktop.data.SavedJobDataSource;
import com.jobportal.desktop.dto.JobDto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SavedJobDataSourceInMemoryImplementation implements SavedJobDataSource {
    private final JobDataSource jobDataSource;
    private final Map<Long, List<Long>> savedJobs = new HashMap<>();

    public SavedJobDataSourceInMemoryImplementation(JobDataSource jobDataSource) {
        this.jobDataSource = jobDataSource;
        savedJobs.put(3L, new ArrayList<>(List.of(3L, 8L, 11L)));
        savedJobs.put(4L, new ArrayList<>(List.of(2L, 10L)));
    }

    @Override
    public List<JobDto> findByUserId(Long userId) {
        List<JobDto> result = new ArrayList<>();
        for (Long jobId : savedJobs.getOrDefault(userId, List.of())) {
            Optional<JobDto> job = jobDataSource.findById(jobId);
            if (job.isPresent()) {
                result.add(job.get());
            }
        }
        return result;
    }

    @Override
    public List<Long> findJobIdsByUserId(Long userId) {
        return new ArrayList<>(savedJobs.getOrDefault(userId, List.of()));
    }

    @Override
    public Optional<JobDto> save(Long userId, Long jobId) {
        List<Long> jobIds = savedJobs.get(userId);
        if (jobIds == null) {
            jobIds = new ArrayList<>();
            savedJobs.put(userId, jobIds);
        }
        if (!jobIds.contains(jobId)) {
            jobIds.add(jobId);
        }
        return jobDataSource.findById(jobId);
    }

    @Override
    public boolean remove(Long userId, Long jobId) {
        List<Long> jobIds = savedJobs.getOrDefault(userId, new ArrayList<>());
        return jobIds.remove(jobId);
    }
}
