package com.jobportal.desktop.data;

import com.jobportal.desktop.models.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyDataSource {
    List<Company> findAll();

    List<Company> findWithActiveJobs();

    Optional<Company> findById(Long id);

    Optional<Company> findByName(String name);

    List<Company> findAllWithJobs();

    List<Company> findAllWithJobsForAdmin();

    Optional<Company> findWithJobsById(Long id);

    Company save(Company company);

    boolean deleteById(Long id);
}
