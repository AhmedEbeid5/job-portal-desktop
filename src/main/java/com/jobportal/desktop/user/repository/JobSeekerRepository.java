package com.jobportal.desktop.user.repository;

import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.User;

import java.util.List;

public interface JobSeekerRepository {
    List<Job> findJobs(String keyword);
    List<Job> searchJobs(JobFilters filters);
    List<Job> findFeaturedJobs(String keyword);
    boolean isSaved(User user, Job job);
    void toggleSaved(User user, Job job);
    void loadSavedJobs(User user);
    JobApplication findApplication(User user, Job job);   // null = not applied yet
    JobApplication apply(User user, Job job, String coverLetter);
}