package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.CompanyDataSource;
import com.jobportal.desktop.data.JobDataSource;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class CompanyDataSourceInMemoryImplementation implements CompanyDataSource {
    private final Instant createdAt = Instant.parse("2026-01-01T00:00:00Z");
    private final List<Company> companies = new ArrayList<>();
    private JobDataSource jobDataSource;

    public CompanyDataSourceInMemoryImplementation() {
        companies.add(company(1, "TechCorp Inc.", "https://placehold.co/200x200?text=TechCorp", "Technology", "Large", "4.5", "New Cairo,Smart Village,Sheikh Zayed", 2010, "TechCorp Inc. is a leading technology company founded in 2010. We're committed to innovation and creating exceptional experiences for our customers and employees.", 15000, "https://www.techcorpinc.com"));
        companies.add(company(2, "Google", "https://www.google.com/s2/favicons?domain=google.com&sz=128", "Technology", "Large", "4.4", "Smart Village,Cairo,New Cairo", 1998, "Google is a leading technology company founded in 1998. We're committed to innovation and creating exceptional experiences for our customers and employees.", 156000, "https://www.google.com"));
        companies.add(company(3, "Microsoft", "https://www.google.com/s2/favicons?domain=microsoft.com&sz=128", "Technology", "Large", "4.4", "Smart Village,New Cairo,Alexandria", 1975, "Microsoft is a leading technology company founded in 1975. We're committed to innovation and creating exceptional experiences for our customers and employees.", 221000, "https://www.microsoft.com"));
        companies.add(company(4, "Apple", "https://www.google.com/s2/favicons?domain=apple.com&sz=128", "Technology", "Large", "4.6", "Cairo,New Cairo,Sheikh Zayed", 1976, "Apple is a leading technology company founded in 1976. We're committed to innovation and creating exceptional experiences for our customers and employees.", 164000, "https://www.apple.com"));
        companies.add(company(5, "Amazon", "https://www.google.com/s2/favicons?domain=amazon.com&sz=128", "E-commerce", "Large", "4.2", "Cairo,6th of October,Alexandria", 1994, "Amazon is a leading e-commerce company founded in 1994. We're committed to innovation and creating exceptional experiences for our customers and employees.", 1540000, "https://www.amazon.com"));
        companies.add(company(6, "Tesla", "https://www.google.com/s2/favicons?domain=tesla.com&sz=128", "Automotive", "Large", "4.3", "New Cairo,Sheikh Zayed,Ain Sokhna", 2003, "Tesla is a leading automotive company founded in 2003. We're committed to innovation and creating exceptional experiences for our customers and employees.", 127855, "https://www.tesla.com"));
        companies.add(company(7, "Netflix", "https://www.google.com/s2/favicons?domain=netflix.com&sz=128", "Entertainment", "Large", "4.7", "Cairo,New Cairo,Maadi", 1997, "Netflix is a leading entertainment company founded in 1997. We're committed to innovation and creating exceptional experiences for our customers and employees.", 12800, "https://www.netflix.com"));
        companies.add(company(8, "Meta", "https://www.google.com/s2/favicons?domain=meta.com&sz=128", "Technology", "Large", "4.1", "Smart Village,Cairo,New Cairo", 2004, "Meta is a leading technology company founded in 2004. We're committed to innovation and creating exceptional experiences for our customers and employees.", 86482, "https://www.meta.com"));
        companies.add(company(9, "Spotify", "https://www.google.com/s2/favicons?domain=spotify.com&sz=128", "Music", "Medium", "4.5", "Cairo,New Cairo,Alexandria", 2006, "Spotify is a leading music company founded in 2006. We're committed to innovation and creating exceptional experiences for our customers and employees.", 9800, "https://www.spotify.com"));
        companies.add(company(10, "Airbnb", "https://www.google.com/s2/favicons?domain=airbnb.com&sz=128", "Travel", "Medium", "4.4", "Cairo,Hurghada,Sharm El Sheikh", 2008, "Airbnb is a leading travel company founded in 2008. We're committed to innovation and creating exceptional experiences for our customers and employees.", 6800, "https://www.airbnb.com"));
        companies.add(company(11, "Uber", "https://www.google.com/s2/favicons?domain=uber.com&sz=128", "Transportation", "Large", "4.0", "Cairo,Giza,Alexandria", 2009, "Uber is a leading transportation company founded in 2009. We're committed to innovation and creating exceptional experiences for our customers and employees.", 32800, "https://www.uber.com"));
        companies.add(company(12, "Slack", "https://www.google.com/s2/favicons?domain=slack.com&sz=128", "Technology", "Medium", "4.6", "New Cairo,Smart Village,Cairo", 2009, "Slack is a leading technology company founded in 2009. We're committed to innovation and creating exceptional experiences for our customers and employees.", 2500, "https://www.slack.com"));
        companies.add(company(13, "Zoom", "https://www.google.com/s2/favicons?domain=zoom.us&sz=128", "Technology", "Medium", "4.5", "Cairo,New Cairo,Maadi", 2011, "Zoom is a leading technology company founded in 2011. We're committed to innovation and creating exceptional experiences for our customers and employees.", 7400, "https://www.zoom.us"));
        companies.add(company(14, "Shopify", "https://www.google.com/s2/favicons?domain=shopify.com&sz=128", "E-commerce", "Medium", "4.3", "Cairo,Smart Village,Alexandria", 2006, "Shopify is a leading e-commerce company founded in 2006. We're committed to innovation and creating exceptional experiences for our customers and employees.", 10000, "https://www.shopify.com"));
        companies.add(company(15, "Square", "https://www.google.com/s2/favicons?domain=squareup.com&sz=128", "Fintech", "Medium", "4.2", "Cairo,New Cairo,Smart Village", 2009, "Square is a leading fintech company founded in 2009. We're committed to innovation and creating exceptional experiences for our customers and employees.", 8000, "https://www.squareup.com"));
        companies.add(company(16, "Stripe", "https://www.google.com/s2/favicons?domain=stripe.com&sz=128", "Fintech", "Medium", "4.7", "New Cairo,Cairo,Smart Village", 2010, "Stripe is a leading fintech company founded in 2010. We're committed to innovation and creating exceptional experiences for our customers and employees.", 8000, "https://www.stripe.com"));
        companies.add(company(17, "Coinbase", "https://www.google.com/s2/favicons?domain=coinbase.com&sz=128", "Cryptocurrency", "Medium", "4.1", "New Cairo,Cairo,Dubai", 2012, "Coinbase is a leading cryptocurrency company founded in 2012. We're committed to innovation and creating exceptional experiences for our customers and employees.", 4700, "https://www.coinbase.com"));
        companies.add(company(18, "Twilio", "https://www.google.com/s2/favicons?domain=twilio.com&sz=128", "Technology", "Medium", "4.3", "Cairo,Smart Village,Alexandria", 2008, "Twilio is a leading technology company founded in 2008. We're committed to innovation and creating exceptional experiences for our customers and employees.", 9100, "https://www.twilio.com"));
        companies.add(company(19, "GitHub", "https://www.google.com/s2/favicons?domain=github.com&sz=128", "Technology", "Medium", "4.5", "Cairo,New Cairo,Smart Village", 2008, "GitHub is a leading technology company founded in 2008. We're committed to innovation and creating exceptional experiences for our customers and employees.", 3000, "https://www.github.com"));
        companies.add(company(20, "Adobe", "https://www.google.com/s2/favicons?domain=adobe.com&sz=128", "Technology", "Large", "4.4", "Cairo,Maadi,New Cairo", 1982, "Adobe is a leading technology company founded in 1982. We're committed to innovation and creating exceptional experiences for our customers and employees.", 29239, "https://www.adobe.com"));
        companies.add(company(21, "Salesforce", "https://www.google.com/s2/favicons?domain=salesforce.com&sz=128", "Technology", "Large", "4.3", "New Cairo,Smart Village,Cairo", 1999, "Salesforce is a leading technology company founded in 1999. We're committed to innovation and creating exceptional experiences for our customers and employees.", 79390, "https://www.salesforce.com"));
        companies.add(company(22, "Oracle", "https://www.google.com/s2/favicons?domain=oracle.com&sz=128", "Technology", "Large", "4.0", "Smart Village,Cairo,Alexandria", 1977, "Oracle is a leading technology company founded in 1977. We're committed to innovation and creating exceptional experiences for our customers and employees.", 164000, "https://www.oracle.com"));
        companies.add(company(23, "IBM", "https://www.google.com/s2/favicons?domain=ibm.com&sz=128", "Technology", "Large", "4.1", "Smart Village,New Cairo,Cairo", 1911, "IBM is a leading technology company founded in 1911. We're committed to innovation and creating exceptional experiences for our customers and employees.", 282100, "https://www.ibm.com"));
        companies.add(company(24, "Intel", "https://www.google.com/s2/favicons?domain=intel.com&sz=128", "Technology", "Large", "4.2", "Smart Village,Cairo,New Cairo", 1968, "Intel is a leading technology company founded in 1968. We're committed to innovation and creating exceptional experiences for our customers and employees.", 131900, "https://www.intel.com"));
        companies.add(company(25, "NVIDIA", "https://www.google.com/s2/favicons?domain=nvidia.com&sz=128", "Technology", "Large", "4.6", "New Cairo,Smart Village,Cairo", 1993, "NVIDIA is a leading technology company founded in 1993. We're committed to innovation and creating exceptional experiences for our customers and employees.", 29600, "https://www.nvidia.com"));
        companies.add(company(26, "Palantir", "https://www.google.com/s2/favicons?domain=palantir.com&sz=128", "Technology", "Medium", "4.2", "New Cairo,Cairo,Smart Village", 2003, "Palantir is a leading technology company founded in 2003. We're committed to innovation and creating exceptional experiences for our customers and employees.", 3838, "https://www.palantir.com"));
        companies.add(company(27, "Snowflake", "https://www.google.com/s2/favicons?domain=snowflake.com&sz=128", "Technology", "Medium", "4.4", "Cairo,Smart Village,New Cairo", 2012, "Snowflake is a leading technology company founded in 2012. We're committed to innovation and creating exceptional experiences for our customers and employees.", 6800, "https://www.snowflake.com"));
        companies.add(company(28, "Databricks", "https://www.google.com/s2/favicons?domain=databricks.com&sz=128", "Technology", "Medium", "4.5", "Smart Village,New Cairo,Cairo", 2013, "Databricks is a leading technology company founded in 2013. We're committed to innovation and creating exceptional experiences for our customers and employees.", 5000, "https://www.databricks.com"));
        companies.add(company(29, "Canva", "https://www.google.com/s2/favicons?domain=canva.com&sz=128", "Technology", "Medium", "4.6", "Cairo,New Cairo,Heliopolis", 2012, "Canva is a leading technology company founded in 2012. We're committed to innovation and creating exceptional experiences for our customers and employees.", 4000, "https://www.canva.com"));
        companies.add(company(30, "Figma", "https://www.google.com/s2/favicons?domain=figma.com&sz=128", "Technology", "Medium", "4.7", "Cairo,Maadi,New Cairo", 2012, "Figma is a leading technology company founded in 2012. We're committed to innovation and creating exceptional experiences for our customers and employees.", 1000, "https://www.figma.com"));
    }

    public void setJobDataSource(JobDataSource jobDataSource) {
        this.jobDataSource = jobDataSource;
    }

    @Override
    public List<Company> findAll() {
        return new ArrayList<>(companies);
    }

    @Override
    public List<Company> findWithActiveJobs() {
        Set<Long> activeCompanyIds = new HashSet<>();
        for (Job job : requireJobDataSource().findAll()) {
            if ("ACTIVE".equals(job.getStatus()) && job.getCompany() != null) {
                activeCompanyIds.add(job.getCompany().getId());
            }
        }
        List<Company> result = new ArrayList<>();
        for (Company company : companies) {
            if (activeCompanyIds.contains(company.getId())) {
                result.add(company);
            }
        }
        return result;
    }

    @Override
    public Optional<Company> findById(Long id) {
        for (Company company : companies) {
            if (company.getId().equals(id)) {
                return Optional.of(company);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Company> findByName(String name) {
        for (Company company : companies) {
            if (company.getName().equalsIgnoreCase(name)) {
                return Optional.of(company);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Company> findAllWithJobs() {
        List<Company> result = new ArrayList<>();
        for (Company company : findWithActiveJobs()) {
            result.add(withJobs(company, true));
        }
        return result;
    }

    @Override
    public List<Company> findAllWithJobsForAdmin() {
        List<Company> result = new ArrayList<>();
        for (Company company : companies) {
            result.add(withJobs(company, false));
        }
        return result;
    }

    @Override
    public Optional<Company> findWithJobsById(Long id) {
        Optional<Company> company = findById(id);
        return company.map(c -> withJobs(c, false));
    }

    @Override
    public Company save(Company company) {
        if (company.getId() == null) {
            long nextId = 1;
            for (Company existing : companies) {
                if (existing.getId() != null && existing.getId() >= nextId) {
                    nextId = existing.getId() + 1;
                }
            }
            company.setId(nextId);
        }
        for (int i = 0; i < companies.size(); i++) {
            if (companies.get(i).getId().equals(company.getId())) {
                companies.set(i, company);
                return company;
            }
        }
        companies.add(company);
        return company;
    }

    @Override
    public boolean deleteById(Long id) {
        for (int i = companies.size() - 1; i >= 0; i--) {
            if (companies.get(i).getId().equals(id)) {
                companies.remove(i);
                return true;
            }
        }
        return false;
    }

    private Company withJobs(Company summary, boolean activeJobsOnly) {
        List<Job> jobs = activeJobsOnly
                ? requireJobDataSource().findActiveByCompanyId(summary.getId())
                : requireJobDataSource().findByCompanyId(summary.getId());
        return new Company(
                summary.getId(),
                summary.getName(),
                summary.getLogo(),
                summary.getIndustry(),
                summary.getSize(),
                summary.getRating(),
                summary.getLocations(),
                summary.getFounded(),
                summary.getDescription(),
                summary.getEmployees(),
                summary.getWebsite(),
                summary.getCreatedAt(),
                summary.getCreatedBy(),
                summary.getUpdatedAt(),
                summary.getUpdatedBy(),
                new ArrayList<>(jobs)
        );
    }

    private JobDataSource requireJobDataSource() {
        if (jobDataSource == null) {
            throw new IllegalStateException("JobDataSource is not wired");
        }
        return jobDataSource;
    }

    private Company company(long id, String name, String logo, String industry, String size, String rating, String locations, int founded, String description, int employees, String website) {
        return new Company(
                id,
                name,
                logo,
                industry,
                size,
                new BigDecimal(rating),
                locations,
                founded,
                description,
                employees,
                website,
                createdAt,
                "SYSTEM",
                createdAt,
                "SYSTEM",
                new ArrayList<>()
        );
    }
}
