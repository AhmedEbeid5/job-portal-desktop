package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.common.components.CompanyCell;
import com.jobportal.desktop.common.components.JobCell;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.user.repository.AdminRepository;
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

import com.jobportal.desktop.common.components.CompanyLogo;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.scene.layout.StackPane;

public class AdminCompaniesController {

    private final AdminRepository adminRepository;

    public AdminCompaniesController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }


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
        //companies.setAll(adminRepository.findAll());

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
                adminRepository.getCompanins()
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

