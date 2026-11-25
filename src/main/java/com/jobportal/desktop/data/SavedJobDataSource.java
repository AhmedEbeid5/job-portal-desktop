package com.jobportal.desktop.data;

import com.jobportal.desktop.dto.JobDto;

import java.util.List;
import java.util.Optional;

public interface SavedJobDataSource {
    List<JobDto> findByUserId(Long userId);

    List<Long> findJobIdsByUserId(Long userId);

    Optional<JobDto> save(Long userId, Long jobId);

    boolean remove(Long userId, Long jobId);
}
