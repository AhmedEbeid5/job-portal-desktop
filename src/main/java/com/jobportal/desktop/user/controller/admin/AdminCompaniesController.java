package com.jobportal.desktop.user.admin.controller;

import com.jobportal.desktop.common.components.CompanyCell;
import com.jobportal.desktop.common.components.JobCell;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.jobportal.desktop.common.components.CompanyCell;
import com.jobportal.desktop.common.components.CompanyLogo;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.StackPane;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class AdminCompaniesController {

    // ---------- List screen ----------
    @FXML private ListView<Company> companiesList;
    @FXML private Button createCompanyBtn;

    // ---------- Details screen ----------
    @FXML private Label pageTitleLabel;
    @FXML private Label nameLabel;
    @FXML private Label metaLabel;
    @FXML private Label activeJobsChip;
    @FXML private Label descriptionLabel;
    @FXML private Label sizeLabel;
    @FXML private Label foundedLabel;
    @FXML private Label employeesLabel;
    @FXML private Label ratingLabel;
    @FXML private Label websiteLabel;
    @FXML private StackPane logoBox;
    @FXML private Button editCompanyBtn;
    @FXML private Button deleteCompanyBtn;
    @FXML private ListView<Job> jobsList;

    @FXML private Button cancelBtn;
    @FXML private Button saveChangesBtn;
    @FXML private Button uploadLogoBtn;
    @FXML private Button previewValidationBtn;

    private final ObservableList<Company> companies = FXCollections.observableArrayList();
    private Company current;

    @FXML
    private void initialize() {
        if (companiesList != null) {          // list screen
            initList();
        }
        if (nameLabel != null) {              // details screen
            initDetails();
        }
        if (cancelBtn != null) {              // create / edit form screen
            initForm();
        }
    }

    // ================= LIST =================
    private void initList() {
        companiesList.setItems(companies);
        companiesList.setCellFactory(lv -> new CompanyCell(this::openCompany));
        companiesList.setPlaceholder(new Label("No companies yet"));
        companiesList.setSelectionModel(null);
        loadCompanies();
        createCompanyBtn.setOnAction(e -> Router.goTo(Screens.ADMIN_CREATE_COMPANY));
    }

    private void openCompany(Company c) {
        Router.goTo(Screens.ADMIN_COMPANY_INFO, c);   // pass the clicked company
    }

    // ================= CREATE / EDIT FORM =================
    private void initForm() {
        uploadLogoBtn.setOnAction(e -> DialogHelper.show(Screens.COMPANY_LOGO_DIALOG, null));
        previewValidationBtn.setOnAction(e -> DialogHelper.show(Screens.REVIEW_COMPANY_DIALOG, null));

        if (saveChangesBtn != null) {         // edit screen
            if (Router.getData() instanceof Company c) {
                current = c;
            }
            cancelBtn.setOnAction(e -> backFromEdit());
            saveChangesBtn.setOnAction(e -> backFromEdit());
        } else {                              // create screen
            cancelBtn.setOnAction(e -> Router.goTo(Screens.ADMIN_COMPANIES));
            createCompanyBtn.setOnAction(e -> Router.goTo(Screens.ADMIN_COMPANIES));
        }
    }

    private void backFromEdit() {
        if (current != null) {
            Router.goTo(Screens.ADMIN_COMPANY_INFO, current);
        } else {
            Router.goTo(Screens.ADMIN_COMPANIES);
        }
    }

    // ================= DETAILS =================
    private void initDetails() {
        if (Router.getData() instanceof Company c) {
            current = c;
            bind(c);

            jobsList.setItems(FXCollections.observableArrayList(
                    c.getJobs() == null ? List.of() : c.getJobs()));
            jobsList.setCellFactory(lv -> new JobCell(this::openJob));
            jobsList.setPlaceholder(new Label("No jobs posted yet"));
            jobsList.setSelectionModel(null);
        }
    }
    private void openJob(Job j) {
        // navigate to the job details screen
    }

    private void bind(Company c) {
        pageTitleLabel.setText(c.getName());
        nameLabel.setText(c.getName());
        metaLabel.setText(join(" · ", c.getIndustry(), c.getLocations()));
        descriptionLabel.setText(orDash(c.getDescription()));

        int jobs = c.getJobs() == null ? 0 : c.getJobs().size();
        activeJobsChip.setText("Active jobs " + jobs);

        sizeLabel.setText(orDash(c.getSize()));
        foundedLabel.setText(c.getFounded() == null ? "—" : String.valueOf(c.getFounded()));
        employeesLabel.setText(c.getEmployees() == null ? "—" : c.getEmployees() + " employees");
        ratingLabel.setText(c.getRating() == null ? "—" : c.getRating() + " / 5");
        websiteLabel.setText(orDash(c.getWebsite()));

        logoBox.getChildren().setAll(CompanyLogo.create(c, 56));
    }

    @FXML
    private void onEditCompany() {
        if (current == null) return;
        Router.goTo(Screens.ADMIN_EDIT_COMPANY, current);
    }

    @FXML
    private void onDeleteCompany() {
        if (current == null) return;
        DeleteCompanyController dialog = DialogHelper.show(Screens.DELETE_COMPANY_DIALOG,
                (DeleteCompanyController c) -> c.setCompany(current));

        if (dialog.isConfirmed()) {
            // companyService.delete(current.getId());
            DialogHelper.show(Screens.COMPANY_DELETED_DIALOG,
                    (CompanyDeletedController c) -> c.setCompany(current));
            Router.goTo(Screens.ADMIN_COMPANIES);
        }
    }

    @FXML
    private void onBack() {
        Router.goTo(Screens.ADMIN_COMPANIES);
    }

    // ================= helpers =================
    private static String orDash(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }

    private static String join(String sep, String... parts) {
        List<String> ok = new ArrayList<>();
        for (String p : parts) if (p != null && !p.isBlank()) ok.add(p);
        return ok.isEmpty() ? "—" : String.join(sep, ok);
    }

    private void loadCompanies() {
        companies.setAll(
                sample(1L,  "Northstar",     "Software / Technology",   "51–200",   "London, UK · Remote",     4.5, 2015, 120, "northstar.io",     1),
                sample(2L,  "Orbit Labs",    "Research / Technology",   "11–50",    "Cambridge, UK",           4.2, 2019, 35,  "orbitlabs.dev",    0),
                sample(3L,  "Nile Systems",  "Software / Technology",   "201–500",  "Cairo, Egypt",            4.3, 2012, 340, "nilesystems.com",  5),
                sample(4L,  "BlueWave Bank", "Finance / Banking",       "1000+",    "Dubai, UAE",              3.9, 1998, 2400,"bluewavebank.com", 8),
                sample(5L,  "GreenLeaf",     "Energy / Sustainability", "51–200",   "Berlin, Germany",         4.6, 2017, 90,  "greenleaf.eco",    2),
                sample(6L,  "Pixelforge",    "Gaming / Media",          "11–50",    "Montreal, Canada · Remote", 4.1, 2020, 28, "pixelforge.gg",   3),
                sample(7L,  "MediCore",      "Healthcare / Biotech",    "501–1000", "Boston, USA",             4.4, 2008, 720, "medicore.health",  0),
                sample(8L,  "Skyline Logistics", "Logistics / Transport","201–500", "Riyadh, Saudi Arabia",    3.8, 2010, 410, "skylinelog.com",   4),
                sample(9L,  "Lumen Learning","Education / EdTech",      "51–200",   "Amsterdam, Netherlands",  4.7, 2016, 110, "lumenlearning.org",6),
                sample(10L, "Cobalt Security","Cybersecurity",          "11–50",    "Tel Aviv, Israel · Remote", 4.5, 2018, 45, "cobaltsec.io",    1)
        );

        // companies.setAll(companyService.findAll());
    }

    //temporary
    private Company sample(Long id, String name, String industry, String size, String locations,
                           double rating, int founded, int employees, String website, int activeJobs) {
        List<Job> jobs = new ArrayList<>();
        for (int i = 0; i < activeJobs; i++) {
            jobs.add(new Job()); // placeholder jobs just to drive the "Active jobs" count
        }
        Instant now = Instant.now();
        return new Company(id, name, null, industry, size, BigDecimal.valueOf(rating), locations,
                founded, name + " is a company in the " + industry.toLowerCase() + " space.",
                employees, "https://" + website, now, "seed", now, "seed", jobs);
    }

    // loadCompanies() and sample(...) stay exactly as you have them
}

