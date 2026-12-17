package com.jobportal.desktop.user.repository.impl;

import com.jobportal.desktop.data.CompanyDataSource;
import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Role;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.AdminRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryAdminRepository implements AdminRepository {

    private final CompanyDataSource companyDataSource;
    private final UserDataSource userDataSource;

    public InMemoryAdminRepository(CompanyDataSource companyDataSource, UserDataSource userDataSource) {
        this.companyDataSource = companyDataSource;
        this.userDataSource = userDataSource;
    }

    @Override
    public void addCompany(Company company) {
        companyDataSource.save(company);
    }

    @Override
    public List<Company> getCompanins() {
        return companyDataSource.findAllWithJobsForAdmin(); // show company list with job counts number
    }

    @Override
    public Optional<Company> getCompanyWithJobs(Long id) {
        return companyDataSource.findWithJobsById(id);
    }

    @Override
    public boolean deleteCompany(Long id) {
        return companyDataSource.deleteById(id);
    }

    @Override
    public List<User> findUsers(String emailQuery) {
        String q = emailQuery == null ? "" : emailQuery.trim().toLowerCase();
        List<User> result = new ArrayList<>();
        for (User user : userDataSource.findAll()) {
            if (isAdmin(user)) continue;
            String email = user.getEmail() == null ? "" : user.getEmail().toLowerCase();
            if (q.isEmpty() || email.contains(q)) {
                result.add(user);
            }
        }
        return result;
    }

    @Override
    public List<Company> getCompaniesForAssignment() {
        return companyDataSource.findAll();
    }

    @Override
    public Optional<User> promoteToEmployer(Long userId) {
        return userDataSource.updateRole(userId, Role.ROLE_EMPLOYER);
    }

    @Override
    public Optional<User> assignCompany(Long userId, Company company) {
        if (company == null || company.getId() == null) return Optional.empty();
        return userDataSource.assignCompany(userId, company.getId(), company.getName());
    }

    private boolean isAdmin(User user) {
        return user.getRole() != null && "ADMIN".equalsIgnoreCase(user.getRole().getName());
    }
}
