package com.jobportal.desktop.user.repository;

import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.User;

import java.util.List;
import java.util.Optional;

public interface AdminRepository {

    public void addCompany(Company company);

    public List<Company> getCompanins ();

    Optional<Company> getCompanyWithJobs(Long id);

    boolean deleteCompany(Long id);

    List<User> findUsers(String emailQuery);

    List<Company> getCompaniesForAssignment();

    Optional<User> promoteToEmployer(Long userId);

    Optional<User> assignCompany(Long userId, Company company);
}
