package com.jobportal.desktop.user.repository;

import com.jobportal.desktop.models.Job;

import java.util.List;

public interface SavedJobRepository {
    List<Job> findByUserId(Long userId);
    void save(Long userId, Long jobId);
    boolean remove(Long userId, Long jobId);
}
