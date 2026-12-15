package com.jobportal.desktop.data;

import com.jobportal.desktop.models.Job;

import java.util.List;
import java.util.Optional;

public interface SavedJobDataSource {
    List<Job> findByUserId(Long userId);

    List<Long> findJobIdsByUserId(Long userId);

    Optional<Job> save(Long userId, Long jobId);

    boolean remove(Long userId, Long jobId);
}
