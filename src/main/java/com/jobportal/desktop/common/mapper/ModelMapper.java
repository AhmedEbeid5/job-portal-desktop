package com.jobportal.desktop.common.mapper;

import com.jobportal.desktop.dto.CompanyDto;
import com.jobportal.desktop.dto.CompanySummaryDto;
import com.jobportal.desktop.dto.ContactResponseDto;
import com.jobportal.desktop.dto.JobApplicationDto;
import com.jobportal.desktop.dto.JobDto;
import com.jobportal.desktop.dto.ProfileDto;
import com.jobportal.desktop.dto.UserDto;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Contact;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.Role;
import com.jobportal.desktop.models.User;

import java.util.ArrayList;
import java.util.List;

// should be deleted after ahmed zizo remove his dto classes and use the models directly
public final class ModelMapper {
    private ModelMapper() {
    }

    public static List<Company> companies(List<CompanySummaryDto> dtos) {
        List<Company> result = new ArrayList<>();
        for (CompanySummaryDto dto : dtos) {
            result.add(company(dto));
        }
        return result;
    }

    public static List<Company> companiesWithJobs(List<CompanyDto> dtos) {
        List<Company> result = new ArrayList<>();
        for (CompanyDto dto : dtos) {
            result.add(company(dto));
        }
        return result;
    }

    public static Company company(CompanySummaryDto dto) {
        if (dto == null) {
            return null;
        }
        Company company = new Company();
        company.setId(dto.getId());
        company.setName(dto.getName());
        company.setLogo(dto.getLogo());
        company.setIndustry(dto.getIndustry());
        company.setSize(dto.getSize());
        company.setRating(dto.getRating());
        company.setLocations(dto.getLocations());
        company.setFounded(dto.getFounded());
        company.setDescription(dto.getDescription());
        company.setEmployees(dto.getEmployees());
        company.setWebsite(dto.getWebsite());
        company.setCreatedAt(dto.getCreatedAt());
        company.setCreatedBy("SYSTEM");
        return company;
    }

    public static Company company(CompanyDto dto) {
        if (dto == null) {
            return null;
        }
        Company company = company(
                new CompanySummaryDto(
                        dto.getId(),
                        dto.getName(),
                        dto.getLogo(),
                        dto.getIndustry(),
                        dto.getSize(),
                        dto.getRating(),
                        dto.getLocations(),
                        dto.getFounded(),
                        dto.getDescription(),
                        dto.getEmployees(),
                        dto.getWebsite(),
                        dto.getCreatedAt()
                )
        );
        List<Job> jobs = new ArrayList<>();
        if (dto.getJobs() != null) {
            for (JobDto jobDto : dto.getJobs()) {
                Job job = job(jobDto);
                job.setCompany(company);
                jobs.add(job);
            }
        }
        company.setJobs(jobs);
        return company;
    }

    public static List<Job> jobs(List<JobDto> dtos) {
        List<Job> result = new ArrayList<>();
        for (JobDto dto : dtos) {
            result.add(job(dto));
        }
        return result;
    }

    public static Job job(JobDto dto) {
        if (dto == null) {
            return null;
        }
        Company company = new Company();
        company.setId(dto.getCompanyId());
        company.setName(dto.getCompanyName());
        company.setLogo(dto.getCompanyLogo());

        Job job = new Job();
        job.setId(dto.getId());
        job.setTitle(dto.getTitle());
        job.setCompany(company);
        job.setLocation(dto.getLocation());
        job.setWorkType(dto.getWorkType());
        job.setJobType(dto.getJobType());
        job.setCategory(dto.getCategory());
        job.setExperienceLevel(dto.getExperienceLevel());
        job.setSalaryMin(dto.getSalaryMin());
        job.setSalaryMax(dto.getSalaryMax());
        job.setSalaryCurrency(dto.getSalaryCurrency());
        job.setSalaryPeriod(dto.getSalaryPeriod());
        job.setDescription(dto.getDescription());
        job.setRequirements(dto.getRequirements());
        job.setBenefits(dto.getBenefits());
        job.setPostedDate(dto.getPostedDate());
        job.setApplicationDeadline(dto.getApplicationDeadline());
        job.setApplicationsCount(dto.getApplicationsCount());
        job.setFeatured(dto.getFeatured());
        job.setUrgent(dto.getUrgent());
        job.setRemote(dto.getRemote());
        job.setStatus(dto.getStatus());
        return job;
    }

    public static List<User> users(List<UserDto> dtos) {
        List<User> result = new ArrayList<>();
        for (UserDto dto : dtos) {
            result.add(user(dto));
        }
        return result;
    }

    public static User user(UserDto dto) {
        if (dto == null) {
            return null;
        }
        Role role = new Role();
        role.setName(dto.getRole());

        Company company = null;
        if (dto.getCompanyId() != null) {
            company = new Company();
            company.setId(dto.getCompanyId());
            company.setName(dto.getCompanyName());
        }

        User user = new User();
        user.setId(dto.getUserId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setMobileNumber(dto.getMobileNumber());
        user.setRole(role);
        user.setCompany(company);
        user.setCreatedAt(dto.getCreatedAt());
        user.setCreatedBy("SYSTEM");
        return user;
    }

    public static List<Profile> profiles(List<ProfileDto> dtos) {
        List<Profile> result = new ArrayList<>();
        for (ProfileDto dto : dtos) {
            result.add(profile(dto));
        }
        return result;
    }

    public static Profile profile(ProfileDto dto) {
        if (dto == null) {
            return null;
        }
        User user = new User();
        user.setId(dto.getUserId());

        Profile profile = new Profile();
        profile.setId(dto.getId());
        profile.setUser(user);
        profile.setJobTitle(dto.getJobTitle());
        profile.setLocation(dto.getLocation());
        profile.setExperienceLevel(dto.getExperienceLevel());
        profile.setProfessionalBio(dto.getProfessionalBio());
        profile.setPortfolioWebsite(dto.getPortfolioWebsite());
        profile.setProfilePicture(dto.getProfilePicture());
        profile.setProfilePictureName(dto.getProfilePictureName());
        profile.setProfilePictureType(dto.getProfilePictureType());
        profile.setResume(dto.getResume());
        profile.setResumeName(dto.getResumeName());
        profile.setResumeType(dto.getResumeType());
        profile.setCreatedAt(dto.getCreatedAt());
        profile.setUpdatedAt(dto.getUpdatedAt());
        profile.setCreatedBy("SYSTEM");
        return profile;
    }

    public static List<JobApplication> jobApplications(List<JobApplicationDto> dtos) {
        List<JobApplication> result = new ArrayList<>();
        for (JobApplicationDto dto : dtos) {
            result.add(jobApplication(dto));
        }
        return result;
    }

    public static JobApplication jobApplication(JobApplicationDto dto) {
        if (dto == null) {
            return null;
        }
        User user = new User();
        user.setId(dto.getUserId());
        user.setName(dto.getUserName());
        user.setEmail(dto.getUserEmail());
        user.setMobileNumber(dto.getUserMobileNumber());

        if (dto.getUserProfile() != null) {
            Profile profile = profile(dto.getUserProfile());
            profile.setUser(user);
            user.setProfile(profile);
        }

        JobApplication application = new JobApplication();
        application.setId(dto.getId());
        application.setUser(user);
        application.setJob(job(dto.getJob()));
        application.setAppliedAt(dto.getAppliedAt());
        application.setCreatedAt(dto.getAppliedAt());
        application.setStatus(dto.getStatus());
        application.setCoverLetter(dto.getCoverLetter());
        application.setNotes(dto.getNotes());
        return application;
    }

    public static List<Contact> contacts(List<ContactResponseDto> dtos) {
        List<Contact> result = new ArrayList<>();
        for (ContactResponseDto dto : dtos) {
            result.add(contact(dto));
        }
        return result;
    }

    public static Contact contact(ContactResponseDto dto) {
        if (dto == null) {
            return null;
        }
        Contact contact = new Contact();
        contact.setId(dto.getId());
        contact.setName(dto.getName());
        contact.setEmail(dto.getEmail());
        contact.setUserType(dto.getUserType());
        contact.setSubject(dto.getSubject());
        contact.setMessage(dto.getMessage());
        contact.setStatus(dto.getStatus());
        contact.setCreatedAt(dto.getCreatedAt());
        contact.setCreatedBy("SYSTEM");
        return contact;
    }
}
