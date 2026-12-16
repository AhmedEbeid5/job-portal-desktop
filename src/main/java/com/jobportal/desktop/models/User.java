package com.jobportal.desktop.models;

import java.util.LinkedHashSet;
import java.util.Set;

public class User extends BaseEntity {
    private Long id;
    private String name;
    private String email;
    private String passwordHash;
    private String mobileNumber;
    private Role role;
    private Company company;
    private Profile profile;
    private Set<Job> savedJobs = new LinkedHashSet<>();
    private Set<JobApplication> jobApplications = new LinkedHashSet<>();

    public User() {
    }

    public User(String name, String email, String mobileNumber) {
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public Set<Job> getSavedJobs() {
        return savedJobs;
    }

    public void setSavedJobs(Set<Job> savedJobs) {
        this.savedJobs = savedJobs;
    }

    public Set<JobApplication> getJobApplications() {
        return jobApplications;
    }

    public void setJobApplications(Set<JobApplication> jobApplications) {
        this.jobApplications = jobApplications;
    }

    public boolean isJobSeeker() {
        return role != null && Role.ROLE_JOB_SEEKER.getName().equals(role.getName());
    }

    public boolean isEmployer() {
        return role != null && Role.ROLE_EMPLOYER.getName().equals(role.getName());
    }

    public boolean isAdmin() {
        return role != null && Role.ROLE_ADMIN.getName().equals(role.getName());
    }
}
