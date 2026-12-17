package com.jobportal.desktop.config;

import com.jobportal.desktop.auth.repository.AuthRepository;
import com.jobportal.desktop.auth.repository.impl.InMemoryAuthRepositoryImpl;
import com.jobportal.desktop.data.CompanyDataSource;
import com.jobportal.desktop.data.ContactDataSource;
import com.jobportal.desktop.data.JobApplicationDataSource;
import com.jobportal.desktop.data.JobDataSource;
import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.data.SavedJobDataSource;
import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.data.data_source_in_memory_implementation.CompanyDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.ContactDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.JobApplicationDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.JobDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.ProfileDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.SavedJobDataSourceInMemoryImplementation;
import com.jobportal.desktop.data.data_source_in_memory_implementation.UserDataSourceInMemoryImplementation;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.AdminRepository;
import com.jobportal.desktop.contact.repository.ContactRepository;
import com.jobportal.desktop.user.repository.EmployerRepository;
import com.jobportal.desktop.user.repository.JobSeekerRepository;
import com.jobportal.desktop.user.repository.impl.InMemoryAdminRepository;
import com.jobportal.desktop.contact.repository.impl.InMemoryContactRepository;
import com.jobportal.desktop.user.repository.impl.InMemoryEmployerRepository;
import com.jobportal.desktop.user.repository.impl.InMemoryJobSeekerRepository;

/**
 * Composition root: created exactly once in JobifyApp.start().
 * Owns the one instance of every data source (i.e. the in-memory state)
 * and every repository built on top of them.
 *
 * Controllers receive repositories from here; they must never construct
 * data sources or repositories themselves.
 */
public final class AppContext {

    // ---- the state: one instance each, for the whole app run ----
    private final CompanyDataSource companyDataSource;
    private final JobDataSource jobDataSource;
    private final UserDataSource userDataSource;
    private final ProfileDataSource profileDataSource;
    private final JobApplicationDataSource jobApplicationDataSource;
    private final SavedJobDataSource savedJobDataSource;
    private final ContactDataSource contactDataSource;

    // ---- repositories: stateless wrappers over the data sources above ----
    private final AdminRepository adminRepository;
    private final ContactRepository contactRepository;
    private final AuthRepository authRepository;
    private final JobSeekerRepository seekerHomeRepository;
    private final EmployerRepository employerRepository;

    // ---- session ----
    private User currentUser;

    public AppContext() {
        // Data sources. Order matters: Job needs Company, Company needs Job (circular),
        // Application needs User + Profile + Job, SavedJob needs Job.
        CompanyDataSourceInMemoryImplementation companies = new CompanyDataSourceInMemoryImplementation();
        JobDataSourceInMemoryImplementation jobs = new JobDataSourceInMemoryImplementation(companies);
        companies.setJobDataSource(jobs);

        this.companyDataSource = companies;
        this.jobDataSource = jobs;
        this.userDataSource = new UserDataSourceInMemoryImplementation();
        this.profileDataSource = new ProfileDataSourceInMemoryImplementation();
        this.jobApplicationDataSource =
                new JobApplicationDataSourceInMemoryImplementation(userDataSource, profileDataSource, jobDataSource);
        this.savedJobDataSource = new SavedJobDataSourceInMemoryImplementation(jobDataSource);
        this.contactDataSource = new ContactDataSourceInMemoryImplementation();

        // Repositories share those same data source instances, so every screen sees the same state.
        this.adminRepository = new InMemoryAdminRepository(companyDataSource, userDataSource);
        this.contactRepository = new InMemoryContactRepository(contactDataSource);
        this.authRepository = new InMemoryAuthRepositoryImpl(userDataSource, profileDataSource);
        this.seekerHomeRepository = new InMemoryJobSeekerRepository(jobDataSource, savedJobDataSource,jobApplicationDataSource);
        this.employerRepository = new InMemoryEmployerRepository(
                companyDataSource, jobDataSource, jobApplicationDataSource, profileDataSource);
        // Add more as they are implemented, e.g.:
        // this.jobRepository = new InMemoryJobRepository(jobDataSource);
        // this.applicationRepository = new InMemoryJobApplicationRepository(jobApplicationDataSource);
    }

    // ---- repositories for controllers ----

    public AdminRepository admin() {
        return adminRepository;
    }
    public ContactRepository contactRepository() {
        return contactRepository;
    }
    public AuthRepository authRepository() {
        return authRepository;
    }
    // ---- session ----

    public void setUser(User user) {
        this.currentUser = user;
    }

    public void signOut() {
        this.currentUser = null;
    }

    public boolean isSignedIn() {
        return currentUser != null;
    }

    public User currentUser() {
        if (currentUser == null) {
            throw new IllegalStateException("No user is signed in");
        }
        return currentUser;
    }

    public Long currentUserId() {
        return currentUser().getId();
    }

    public JobSeekerRepository getSeekerHomeRepository() {
        return seekerHomeRepository;
    }

    public EmployerRepository employerRepository() {
        return employerRepository;
    }

    // ---- raw data sources ----
    // Exposed only for repositories not created here yet and for auth/demo code.
    // Controllers should go through a repository, not these.

    public CompanyDataSource companyDataSource()          { return companyDataSource; }
    public JobDataSource jobDataSource()                  { return jobDataSource; }
    public UserDataSource userDataSource()                { return userDataSource; }
    public ProfileDataSource profileDataSource()          { return profileDataSource; }
    public JobApplicationDataSource jobApplicationDataSource() { return jobApplicationDataSource; }
    public SavedJobDataSource savedJobDataSource()        { return savedJobDataSource; }
    public ContactDataSource contactDataSource()          { return contactDataSource; }
}
