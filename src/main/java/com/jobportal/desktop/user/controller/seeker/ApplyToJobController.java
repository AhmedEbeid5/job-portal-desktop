package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.user.repository.JobSeekerRepository;

public class ApplyToJobController {
    private final JobSeekerRepository repository;

    public ApplyToJobController(JobSeekerRepository repository) {
        this.repository = repository;
    }
}
