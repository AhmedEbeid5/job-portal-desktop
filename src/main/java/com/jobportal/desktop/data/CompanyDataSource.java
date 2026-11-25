package com.jobportal.desktop.data;

import com.jobportal.desktop.dto.CompanyDto;
import com.jobportal.desktop.dto.CompanySummaryDto;

import java.util.List;
import java.util.Optional;

public interface CompanyDataSource {
    List<CompanySummaryDto> findAllSummaries();

    List<CompanySummaryDto> findSummariesWithActiveJobs();

    Optional<CompanySummaryDto> findSummaryById(Long id);

    Optional<CompanySummaryDto> findSummaryByName(String name);

    List<CompanyDto> findAllWithJobs();

    List<CompanyDto> findAllWithJobsForAdmin();

    Optional<CompanyDto> findWithJobsById(Long id);
}
