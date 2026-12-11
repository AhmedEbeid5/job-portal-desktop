package com.jobportal.desktop.data;

import com.jobportal.desktop.common.api.AuthResponseFactory;
import com.jobportal.desktop.data.data_source_in_memory_implementation.CompanyDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.ContactDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.JobApplicationDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.JobDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.ProfileDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.SavedJobDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.UserDataSourceInMemoryImplementation;
import com.jobportal.desktop.dto.ApiResponseDto;
import com.jobportal.desktop.dto.CompanyDto;
import com.jobportal.desktop.dto.CompanySummaryDto;
import com.jobportal.desktop.dto.ContactResponseDto;
import com.jobportal.desktop.dto.ErrorResponseDto;
import com.jobportal.desktop.dto.JobApplicationDto;
import com.jobportal.desktop.dto.JobDto;
import com.jobportal.desktop.dto.LoginResponseDto;
import com.jobportal.desktop.dto.PageResponseDto;
import com.jobportal.desktop.dto.ProfileDto;
import com.jobportal.desktop.dto.UserDto;
import com.jobportal.desktop.dto.ValidationErrorResponseDto;

import java.util.List;
import java.util.Optional;

public final class JobPortalInMemoryData {
    private final CompanyDataSource companyDataSource;
    private final JobDataSource jobDataSource;
    private final UserDataSource userDataSource;
    private final ProfileDataSource profileDataSource;
    private final JobApplicationDataSource jobApplicationDataSource;
    private final SavedJobDataSource savedJobDataSource;
    private final ContactDataSource contactDataSource;

    public JobPortalInMemoryData() {
        CompanyDataSourceInMemoryImplementation companyImplementation = new CompanyDataSourceInMemoryImplementation();
        JobDataSourceInMemoryImplementation jobImplementation = new JobDataSourceInMemoryImplementation(companyImplementation);
        companyImplementation.setJobDataSource(jobImplementation);

        this.companyDataSource = companyImplementation;
        this.jobDataSource = jobImplementation;
        this.userDataSource = new UserDataSourceInMemoryImplementation();
        this.profileDataSource = new ProfileDataSourceInMemoryImplementation();
        this.jobApplicationDataSource = new JobApplicationDataSourceInMemoryImplementation(this.userDataSource, this.profileDataSource, this.jobDataSource);
        this.savedJobDataSource = new SavedJobDataSourceInMemoryImplementation(this.jobDataSource);
        this.contactDataSource = new ContactDataSourceInMemoryImplementation();
    }

    public JobPortalInMemoryData(CompanyDataSource companyDataSource, JobDataSource jobDataSource, UserDataSource userDataSource, ProfileDataSource profileDataSource, JobApplicationDataSource jobApplicationDataSource, SavedJobDataSource savedJobDataSource, ContactDataSource contactDataSource) {
        this.companyDataSource = companyDataSource;
        this.jobDataSource = jobDataSource;
        this.userDataSource = userDataSource;
        this.profileDataSource = profileDataSource;
        this.jobApplicationDataSource = jobApplicationDataSource;
        this.savedJobDataSource = savedJobDataSource;
        this.contactDataSource = contactDataSource;
    }

    public List<CompanySummaryDto> companies() {
        return companyDataSource.findAllSummaries();
    }

    public List<CompanyDto> companiesWithJobs() {
        return companyDataSource.findAllWithJobs();
    }

    public List<JobDto> jobs() {
        return jobDataSource.findAll();
    }

    public List<UserDto> users() {
        return userDataSource.findAll();
    }

    public List<ProfileDto> profiles() {
        return profileDataSource.findAll();
    }

    public List<JobApplicationDto> jobApplications() {
        return jobApplicationDataSource.findAll();
    }

    public List<JobApplicationDto> jobApplications(Long userId) {
        return jobApplicationDataSource.findByUserId(userId);
    }

    public List<JobDto> savedJobs(Long userId) {
        return savedJobDataSource.findByUserId(userId);
    }

    public List<ContactResponseDto> contacts() {
        return contactDataSource.findAll();
    }

    public PageResponseDto<ContactResponseDto> contactPage(int pageNumber, int pageSize, String sortBy, String sortDir) {
        return contactDataSource.findPage(pageNumber, pageSize, sortBy, sortDir);
    }

    public LoginResponseDto login() {
        return AuthResponseFactory.login(userDataSource);
    }

    // public RefreshResponseDto refresh() {
    //     return AuthResponseFactory.refresh();
    // }

    // public CsrfTokenDto csrfToken() {
    //     return CsrfTokenProvider.get();
    // }

    public ApiResponseDto<Void> successResponse() {
        return AuthResponseFactory.logoutResponse();
    }

    public Optional<ErrorResponseDto> errorResponse() {
        return Optional.of(AuthResponseFactory.errorResponse());
    }

    public Optional<ValidationErrorResponseDto> validationErrorResponse() {
        return Optional.of(AuthResponseFactory.validationErrorResponse());
    }
}
