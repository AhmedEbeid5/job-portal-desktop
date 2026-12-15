package com.jobportal.desktop.user.repository.impl;

import com.jobportal.desktop.data.CompanyDataSource;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.user.repository.AdminRepository;

import java.util.List;

public class InMemoryAdminRepository implements AdminRepository {

private CompanyDataSource companyDataSource;

 public InMemoryAdminRepository(CompanyDataSource companyDataSource) {
     this.companyDataSource = companyDataSource;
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
    public boolean deleteCompany(Long id) {
        return companyDataSource.deleteById(id);
    }

}
