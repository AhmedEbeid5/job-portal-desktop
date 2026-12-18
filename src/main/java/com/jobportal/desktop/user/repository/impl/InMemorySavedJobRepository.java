package com.jobportal.desktop.user.repository.impl;

import com.jobportal.desktop.data.SavedJobDataSource;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.user.repository.SavedJobRepository;

import java.util.List;

public class InMemorySavedJobRepository implements SavedJobRepository {

    private final SavedJobDataSource savedJobDataSource;

    public InMemorySavedJobRepository(SavedJobDataSource savedJobDataSource) {
        this.savedJobDataSource = savedJobDataSource;
    }

    @Override
    public List<Job> findByUserId(Long userId) {
        return savedJobDataSource.findByUserId(userId);
    }

    @Override
    public void save(Long userId, Long jobId) {
        savedJobDataSource.save(userId, jobId);
    }

    @Override
    public boolean remove(Long userId, Long jobId) {
        return savedJobDataSource.remove(userId, jobId);
    }
}
