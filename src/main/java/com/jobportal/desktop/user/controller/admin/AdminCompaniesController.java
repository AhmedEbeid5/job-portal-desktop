package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.common.components.CompanyCell;
import com.jobportal.desktop.common.components.JobCell;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.validation.FormValidator;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.user.repository.AdminRepository;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    @FXML private GridPane companyHeader;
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
   // @FXML private Label ratingLabel;
    @FXML private Label websiteLabel;
    @FXML private StackPane logoBox;
    @FXML private Button editCompanyBtn;
    @FXML private Button deleteCompanyBtn;
    @FXML private ListView<Job> jobsList;

    @FXML private Button cancelBtn;
    @FXML private Button saveChangesBtn;
    @FXML private Button uploadLogoBtn;
    @FXML private Button previewValidationBtn;
    @FXML private Label formErrorLabel;

// ========company details ============
    @FXML private TextField companyNameField;
    @FXML private TextField industryField;
    @FXML private TextField companySizeField;
    @FXML private TextField locationsField;
    @FXML private TextField foundingYearField;
    @FXML private TextField employeeCountField;
    @FXML private TextField websiteField;
    @FXML private TextArea descriptionArea;
    @FXML private TextField logoLinkField;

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
        alignHeaderWithScrollbar();
    }

    /**
     * The list rows live inside the ListView viewport, which is narrowed by the vertical
     * scrollbar when it is visible, while the header GridPane spans the full card width.
     * Reserve the scrollbar's width on the header so column percentages line up.
     */
    private void alignHeaderWithScrollbar() {
        if (companyHeader == null) return;
        Platform.runLater(() -> {
            companiesList.applyCss();
            companiesList.layout();
            Node bar = companiesList.lookup(".scroll-bar:vertical");
            if (!(bar instanceof Region scrollBar)) return;

            DoubleBinding scrollbarWidth = Bindings.createDoubleBinding(
                    () -> scrollBar.isVisible() ? scrollBar.getWidth() : 0.0,
                    scrollBar.visibleProperty(),
                    scrollBar.widthProperty());

            companyHeader.paddingProperty().bind(Bindings.createObjectBinding(
                    () -> new Insets(0, scrollbarWidth.get(), 0, 0), scrollbarWidth));
        });
    }

    private void openCompany(Company c) {
        Router.goTo(Screens.ADMIN_COMPANY_INFO, c);   // pass the clicked company
    }
    private static String nz(String s) { return s == null ? "" : s; }

    private void onUpdateCompany() {
        if (current == null) {                        // no company passed in → back to list
            Router.goTo(Screens.ADMIN_COMPANIES);
            return;
        }

        String error = validateCompanyForm();
        if (error != null) {
            showFormError(error);
            return;
        }
        clearFormError();

        current.setName(text(companyNameField));
        current.setIndustry(text(industryField));
        current.setSize(text(companySizeField));
        current.setLocations(text(locationsField));
        current.setFounded(integerOrNull(foundingYearField));
        current.setEmployees(integerOrNull(employeeCountField));
        current.setWebsite(text(websiteField));
        current.setDescription(text(descriptionArea));
        current.setLogo(text(logoLinkField));
        current.setUpdatedAt(Instant.now());
        current.setUpdatedBy("ADMIN");
        // id, rating, jobs, createdAt/createdBy are kept as-is

        adminRepository.addCompany(current);                  // replaces by id in CompanyDataSource
        Router.goTo(Screens.ADMIN_COMPANY_INFO, current);     // details show the new values
    }
    // ================= CREATE / EDIT FORM =================
    private void initForm() {
        clearFormError();
        // clear the red border as soon as a field has content
        for (TextInputControl control : formFields()) {
            control.textProperty().addListener((obs, old, value) -> {
                if (value != null && !value.isBlank()) {
                    setFieldError(control, false);
                }
            });
        }

        if (saveChangesBtn != null) {          // edit screen
            if (Router.getData() instanceof Company c) {
                current = c;
            }
            if (current != null) {
                companyNameField.setText(nz(current.getName()));
                industryField.setText(nz(current.getIndustry()));
                companySizeField.setText(nz(current.getSize()));
                locationsField.setText(nz(current.getLocations()));
                foundingYearField.setText(current.getFounded() == null ? "" : String.valueOf(current.getFounded()));
                employeeCountField.setText(current.getEmployees() == null ? "" : String.valueOf(current.getEmployees()));
                websiteField.setText(nz(current.getWebsite()));
                logoLinkField.setText(nz(current.getLogo()));
                descriptionArea.setText(nz(current.getDescription()));
            }
            cancelBtn.setOnAction(e -> backFromEdit());
            saveChangesBtn.setOnAction(e -> onUpdateCompany());
        }
        else {                               // create screen ← add this
            cancelBtn.setOnAction(e -> Router.goTo(Screens.ADMIN_COMPANIES));
            createCompanyBtn.setOnAction(e -> onCreateCompany());
        }
    }

    private void onCreateCompany() {
        String error = validateCompanyForm();
        if (error != null) {
            showFormError(error);
            return;
        }
        clearFormError();

        Company company = new Company();
        company.setName(text(companyNameField));
        company.setIndustry(text(industryField));
        company.setSize(text(companySizeField));
        company.setLocations(text(locationsField));
        company.setFounded(integerOrNull(foundingYearField));
        company.setEmployees(integerOrNull(employeeCountField));
        company.setWebsite(text(websiteField));
        company.setDescription(text(descriptionArea));

        // No rating input on the create form, and the logo upload dialog
        // doesn't return a file yet. CompanyLogo falls back to initials.
        company.setRating(null);
        company.setLogo(text(logoLinkField));

        Instant now = Instant.now();
        company.setCreatedAt(now);
        company.setCreatedBy(Router.context().currentUser().getName());
        company.setUpdatedAt(now);
        company.setUpdatedBy(Router.context().currentUser().getName());

        adminRepository.addCompany(company);          // saves into CompanyDataSource
        Router.goTo(Screens.ADMIN_COMPANIES);         // list reloads from the repo
    }



    private static String text(TextInputControl control) {
        if (control == null || control.getText() == null) return "";
        return control.getText().trim();
    }



    private static Integer integerOrNull(TextField field) {
        String value = text(field);
        if (value.isEmpty()) return null;
        try {
            return Integer.valueOf(value);
        } catch (NumberFormatException e) {
            return null; // blank/invalid year or employee count
        }
    }

    /** Validates every required field on the create/edit form. */
    private String validateCompanyForm() {
        String error = FormValidator.validateCompany(
                text(companyNameField), text(industryField), text(companySizeField),
                text(locationsField), text(foundingYearField), text(employeeCountField),
                text(websiteField), text(logoLinkField), text(descriptionArea));

        markFieldError(companyNameField, "Company name is required.".equals(error));
        markFieldError(industryField, "Industry is required.".equals(error));
        markFieldError(companySizeField, "Company size is required.".equals(error));
        markFieldError(locationsField, "Locations is required.".equals(error));
        markFieldError(foundingYearField, error != null && error.contains("founding year"));
        markFieldError(employeeCountField, error != null && error.contains("employee count"));
        markFieldError(websiteField, error != null && error.contains("website"));
        markFieldError(logoLinkField, error != null && error.contains("logo"));
        markFieldError(descriptionArea, "Description is required.".equals(error));

        return error;
    }

    private static void markFieldError(TextInputControl control, boolean invalid) {
        setFieldError(control, invalid);
    }

    private void showFormError(String message) {
        if (formErrorLabel == null) return;
        formErrorLabel.setText(message);
        formErrorLabel.setVisible(true);
        formErrorLabel.setManaged(true);
    }

    private void clearFormError() {
        if (formErrorLabel == null) return;
        formErrorLabel.setText("");
        formErrorLabel.setVisible(false);
        formErrorLabel.setManaged(false);
    }

    private List<TextInputControl> formFields() {
        return List.of(companyNameField, industryField, companySizeField, locationsField,
                foundingYearField, employeeCountField, websiteField, logoLinkField, descriptionArea);
    }

    private static void setFieldError(Control control, boolean error) {
        if (control == null) return;
        if (error) {
            if (!control.getStyleClass().contains("input-error")) {
                control.getStyleClass().add("input-error");
            }
        } else {
            control.getStyleClass().remove("input-error");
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
            Company loaded = c;
            if (c.getId() != null) {
                Optional<Company> fromRepo = adminRepository.getCompanyWithJobs(c.getId());
                if (fromRepo.isPresent()) {
                    loaded = fromRepo.get();
                }
            }
            current = loaded;
            bind(loaded);

            jobsList.setItems(FXCollections.observableArrayList(
                    loaded.getJobs() == null ? List.of() : loaded.getJobs()));
            jobsList.setCellFactory(lv -> new JobCell());
            jobsList.setPlaceholder(new Label("No jobs posted yet"));
            jobsList.setSelectionModel(null);
        }
    }

    private void bind(Company c) {
        pageTitleLabel.setText(c.getName());
        nameLabel.setText(c.getName());
        metaLabel.setText(join(" - ", c.getIndustry(), c.getLocations()));
        descriptionLabel.setText(orDash(c.getDescription()));

        int activeJobs = 0;
        if (c.getJobs() != null) {
            for (Job job : c.getJobs()) {
                if (job.getStatus() != null && "ACTIVE".equalsIgnoreCase(job.getStatus())) {
                    activeJobs++;
                }
            }
        }
        activeJobsChip.setText("Active jobs " + activeJobs);

        sizeLabel.setText(orDash(c.getSize()));
        foundedLabel.setText(c.getFounded() == null ? "-" : String.valueOf(c.getFounded()));
        employeesLabel.setText(c.getEmployees() == null ? "-" : c.getEmployees() + " employees");
        // ratingLabel.setText(c.getRating() == null ? "-" : c.getRating() + " / 5");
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
            if (current.getId() != null) {
                adminRepository.deleteCompany(current.getId());
            }
            DialogHelper.show(Screens.COMPANY_DELETED_DIALOG,
                    (CompanyDeletedController c) -> c.setCompany(current));
            current = null;
            Router.goTo(Screens.ADMIN_COMPANIES);
        }
    }

    @FXML
    private void onBack() {
        Router.goTo(Screens.ADMIN_COMPANIES);
    }

    // ================= helpers =================
    private static String orDash(String s) {
        return (s == null || s.isBlank()) ? "-" : s;
    }

    private static String join(String sep, String... parts) {
        List<String> ok = new ArrayList<>();
        for (String p : parts) if (p != null && !p.isBlank()) ok.add(p);
        return ok.isEmpty() ? "-" : String.join(sep, ok);
    }

    private void loadCompanies() {
        companies.setAll(
                adminRepository.getCompanins()
        );

        // companies.setAll(companyService.findAll());
    }
}

