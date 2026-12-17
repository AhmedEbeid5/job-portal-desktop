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
        companies.add(company(1, "NileTech Solutions", "https://ui-avatars.com/api/?name=NileTech+Solutions&background=0D47A1&color=fff", "Technology", "Large", "4.5", "Cairo,New Cairo,Smart Village", 2010, "NileTech Solutions is a leading Egyptian software company building products for businesses across the Middle East and Africa.", 1500, "https://www.niletech.eg"));
        companies.add(company(2, "Delta Digital", "https://ui-avatars.com/api/?name=Delta+Digital&background=1565C0&color=fff", "Technology", "Large", "4.4", "Cairo,Alexandria,Mansoura", 2012, "Delta Digital delivers cloud, web, and mobile solutions for Egyptian enterprises and startups.", 1200, "https://www.deltadigital.eg"));
        companies.add(company(3, "CairoSoft", "https://ui-avatars.com/api/?name=CairoSoft&background=0277BD&color=fff", "Technology", "Large", "4.4", "Nasr City,Maadi,New Cairo", 2008, "CairoSoft builds enterprise software and provides IT consulting for banks and telecom companies in Egypt.", 900, "https://www.cairosoft.eg"));
        companies.add(company(4, "Pharos Systems", "https://ui-avatars.com/api/?name=Pharos+Systems&background=00838F&color=fff", "Technology", "Large", "4.6", "Alexandria,Cairo,Smart Village", 2005, "Pharos Systems specializes in fintech, payments, and secure digital platforms across Egypt.", 800, "https://www.pharossystems.eg"));
        companies.add(company(5, "Souq Misr", "https://ui-avatars.com/api/?name=Souq+Misr&background=2E7D32&color=fff", "E-commerce", "Large", "4.2", "Cairo,Giza,6th of October", 2014, "Souq Misr is a fast-growing Egyptian e-commerce marketplace connecting local brands with customers nationwide.", 3200, "https://www.souqmisr.eg"));
        companies.add(company(6, "Misr Auto Tech", "https://ui-avatars.com/api/?name=Misr+Auto&background=558B2F&color=fff", "Automotive", "Large", "4.3", "6th of October,Giza,Cairo", 2009, "Misr Auto Tech develops smart mobility and automotive technology solutions for the Egyptian market.", 1100, "https://www.misrautotech.eg"));
        companies.add(company(7, "Cairo Media Group", "https://ui-avatars.com/api/?name=Cairo+Media&background=C62828&color=fff", "Entertainment", "Large", "4.7", "Cairo,New Cairo,Maadi", 2001, "Cairo Media Group produces digital entertainment, streaming content, and creative media across the region.", 650, "https://www.cairomedia.eg"));
        companies.add(company(8, "Octopus Connect", "https://ui-avatars.com/api/?name=Octopus+Connect&background=6A1B9A&color=fff", "Technology", "Large", "4.1", "Smart Village,Cairo,Alexandria", 2013, "Octopus Connect builds social, communication, and community platforms for users in Egypt and MENA.", 540, "https://www.octopusconnect.eg"));
        companies.add(company(9, "Nile Tunes", "https://ui-avatars.com/api/?name=Nile+Tunes&background=AD1457&color=fff", "Music", "Medium", "4.5", "Cairo,Alexandria,Giza", 2016, "Nile Tunes is an Egyptian music streaming and audio content platform celebrating Arabic talent.", 180, "https://www.niletunes.eg"));
        companies.add(company(10, "Safar Travel", "https://ui-avatars.com/api/?name=Safar+Travel&background=EF6C00&color=fff", "Travel", "Medium", "4.4", "Hurghada,Sharm El Sheikh,Cairo", 2011, "Safar Travel offers travel booking, tours, and hospitality tech services across Egypt's top destinations.", 260, "https://www.safartravel.eg"));
        companies.add(company(11, "Masr Move", "https://ui-avatars.com/api/?name=Masr+Move&background=4527A0&color=fff", "Transportation", "Large", "4.0", "Cairo,Giza,New Cairo", 2017, "Masr Move provides smart ride-hailing and logistics solutions for Egyptian cities.", 2100, "https://www.masrmove.eg"));
        companies.add(company(12, "Tawasol Apps", "https://ui-avatars.com/api/?name=Tawasol+Apps&background=283593&color=fff", "Technology", "Medium", "4.6", "New Cairo,Smart Village,Cairo", 2015, "Tawasol Apps builds collaboration and productivity tools for teams across Egypt and the Gulf.", 320, "https://www.tawasolapps.eg"));
        companies.add(company(13, "Wasla Communications", "https://ui-avatars.com/api/?name=Wasla+Comms&background=00695C&color=fff", "Technology", "Medium", "4.5", "Cairo,Maadi,Alexandria", 2018, "Wasla Communications delivers video, voice, and remote collaboration solutions for Egyptian businesses.", 210, "https://www.wasla.eg"));
        companies.add(company(14, "Bazarna", "https://ui-avatars.com/api/?name=Bazarna&background=F9A825&color=000", "E-commerce", "Medium", "4.3", "Cairo,Giza,Tanta", 2019, "Bazarna helps Egyptian merchants launch online stores and reach customers across the country.", 400, "https://www.bazarna.eg"));
        companies.add(company(15, "Fawry Plus", "https://ui-avatars.com/api/?name=Fawry+Plus&background=F57F17&color=000", "Fintech", "Medium", "4.2", "Cairo,New Cairo,6th of October", 2010, "Fawry Plus provides digital payments and financial services for Egyptian consumers and merchants.", 1800, "https://www.fawryplus.eg"));
        companies.add(company(16, "Kashat Pay", "https://ui-avatars.com/api/?name=Kashat+Pay&background=4E342E&color=fff", "Fintech", "Medium", "4.7", "Cairo,Smart Village,Alexandria", 2017, "Kashat Pay builds secure payment infrastructure and digital wallets for the Egyptian market.", 350, "https://www.kashatpay.eg"));
        companies.add(company(17, "Masary Finance", "https://ui-avatars.com/api/?name=Masary+Finance&background=37474F&color=fff", "Cryptocurrency", "Medium", "4.1", "Cairo,New Cairo,Dubai", 2020, "Masary Finance offers compliant digital asset and blockchain services for the MENA region.", 120, "https://www.masaryfinance.eg"));
        companies.add(company(18, "Nabd Cloud", "https://ui-avatars.com/api/?name=Nabd+Cloud&background=1B5E20&color=fff", "Technology", "Medium", "4.3", "Cairo,Alexandria,Mansoura", 2014, "Nabd Cloud provides messaging, APIs, and cloud communication services for Egyptian developers.", 280, "https://www.nabdcloud.eg"));
        companies.add(company(19, "CodeCairo", "https://ui-avatars.com/api/?name=CodeCairo&background=263238&color=fff", "Technology", "Medium", "4.5", "Cairo,Smart Village,New Cairo", 2016, "CodeCairo builds developer tools and open-source-friendly platforms for the Egyptian tech community.", 150, "https://www.codecairo.eg"));
        companies.add(company(20, "Pixel Nile", "https://ui-avatars.com/api/?name=Pixel+Nile&background=B71C1C&color=fff", "Technology", "Large", "4.4", "Cairo,Maadi,Heliopolis", 2011, "Pixel Nile creates creative software and digital design solutions for agencies and brands in Egypt.", 600, "https://www.pixelnile.eg"));
        companies.add(company(21, "Oasis CRM", "https://ui-avatars.com/api/?name=Oasis+CRM&background=01579B&color=fff", "Technology", "Large", "4.3", "New Cairo,Smart Village,Cairo", 2013, "Oasis CRM delivers customer relationship and sales platforms tailored for Egyptian enterprises.", 700, "https://www.oasiscrm.eg"));
        companies.add(company(22, "Amun Data Systems", "https://ui-avatars.com/api/?name=Amun+Data&background=33691E&color=fff", "Technology", "Large", "4.0", "Cairo,Smart Village,Alexandria", 2007, "Amun Data Systems provides enterprise databases, ERP, and business software for large Egyptian organizations.", 950, "https://www.amundata.eg"));
        companies.add(company(23, "Pyramid Analytics", "https://ui-avatars.com/api/?name=Pyramid+Analytics&background=1A237E&color=fff", "Technology", "Large", "4.1", "Cairo,New Cairo,Giza", 2009, "Pyramid Analytics helps Egyptian companies modernize operations with AI, data, and consulting services.", 1300, "https://www.pyramidanalytics.eg"));
        companies.add(company(24, "Silicon Waha", "https://ui-avatars.com/api/?name=Silicon+Waha&background=004D40&color=fff", "Technology", "Large", "4.2", "Smart Village,Cairo,Assiut", 2012, "Silicon Waha designs electronics and embedded systems, supporting Egypt's growing hardware ecosystem.", 500, "https://www.siliconwaha.eg"));
        companies.add(company(25, "Delta AI Labs", "https://ui-avatars.com/api/?name=Delta+AI&background=311B92&color=fff", "Technology", "Large", "4.6", "Cairo,New Cairo,Alexandria", 2018, "Delta AI Labs builds machine learning and computer vision products for Egyptian and regional clients.", 240, "https://www.deltaailabs.eg"));
        companies.add(company(26, "Insight Egypt", "https://ui-avatars.com/api/?name=Insight+Egypt&background=455A64&color=fff", "Technology", "Medium", "4.2", "Cairo,Smart Village,New Cairo", 2015, "Insight Egypt delivers data platforms and decision intelligence for public and private sector clients.", 190, "https://www.insightegypt.eg"));
        companies.add(company(27, "Cloud Kheir", "https://ui-avatars.com/api/?name=Cloud+Kheir&background=0277BD&color=fff", "Technology", "Medium", "4.4", "New Cairo,Cairo,Alexandria", 2019, "Cloud Kheir offers cloud data warehousing and analytics services for fast-growing Egyptian startups.", 160, "https://www.cloudkheir.eg"));
        companies.add(company(28, "Data Nile Labs", "https://ui-avatars.com/api/?name=Data+Nile&background=00897B&color=fff", "Technology", "Medium", "4.5", "Cairo,Smart Village,Mansoura", 2020, "Data Nile Labs builds data engineering and AI pipelines for businesses across Egypt.", 140, "https://www.datanilelabs.eg"));
        companies.add(company(29, "Takhyeel Studio", "https://ui-avatars.com/api/?name=Takhyeel+Studio&background=D81B60&color=fff", "Technology", "Medium", "4.6", "Cairo,Heliopolis,New Cairo", 2018, "Takhyeel Studio creates design tools and creative digital experiences for Egyptian brands and creators.", 110, "https://www.takhyeelstudio.eg"));
        companies.add(company(30, "Sands Design House", "https://ui-avatars.com/api/?name=Sands+Design&background=5E35B1&color=fff", "Technology", "Medium", "4.7", "Cairo,Maadi,Alexandria", 2019, "Sands Design House builds collaborative design and product tools for teams across Egypt and MENA.", 95, "https://www.sandsdesign.eg"));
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
