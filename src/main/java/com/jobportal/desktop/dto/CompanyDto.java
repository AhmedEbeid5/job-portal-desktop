package com.jobportal.desktop.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class CompanyDto {
    private Long id;
    private String name;
    private String logo;
    private String industry;
    private String size;
    private BigDecimal rating;
    private String locations;
    private Integer founded;
    private String description;
    private Integer employees;
    private String website;
    private Instant createdAt;
    private List<JobDto> jobs;

    public CompanyDto() {
    }

    public CompanyDto(Long id, String name, String logo, String industry, String size, BigDecimal rating, String locations, Integer founded, String description, Integer employees, String website, Instant createdAt, List<JobDto> jobs) {
        this.id = id;
        this.name = name;
        this.logo = logo;
        this.industry = industry;
        this.size = size;
        this.rating = rating;
        this.locations = locations;
        this.founded = founded;
        this.description = description;
        this.employees = employees;
        this.website = website;
        this.createdAt = createdAt;
        this.jobs = jobs;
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

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public String getLocations() {
        return locations;
    }

    public void setLocations(String locations) {
        this.locations = locations;
    }

    public Integer getFounded() {
        return founded;
    }

    public void setFounded(Integer founded) {
        this.founded = founded;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getEmployees() {
        return employees;
    }

    public void setEmployees(Integer employees) {
        this.employees = employees;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public List<JobDto> getJobs() {
        return jobs;
    }

    public void setJobs(List<JobDto> jobs) {
        this.jobs = jobs;
    }
}
