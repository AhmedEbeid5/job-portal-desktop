package com.jobportal.desktop.user.repository;

public class JobFilters {
    private final String keyword;
    private final String location;
    private final String category;
    private final String jobType;
    private final String workType;
    private final String experienceLevel;

    public JobFilters(String keyword, String location, String category, String jobType,
                      String workType, String experienceLevel) {
        this.keyword = keyword;
        this.location = location;
        this.category = category;
        this.jobType = jobType;
        this.workType = workType;
        this.experienceLevel = experienceLevel;
    }

    public String getKeyword() {
        return keyword;
    }

    public String getLocation() {
        return location;
    }

    public String getCategory() {
        return category;
    }

    public String getJobType() {
        return jobType;
    }

    public String getWorkType() {
        return workType;
    }

    public String getExperienceLevel() {
        return experienceLevel;
    }

}