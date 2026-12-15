package com.jobportal.desktop.user.repository;

import com.jobportal.desktop.models.Company;

import java.util.List;

public interface AdminRepository {

    public void addCompany(Company company);

    public List<Company> getCompanins ();

    boolean deleteCompany(Long id);
}
