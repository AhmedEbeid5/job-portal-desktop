package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.common.validation.FormValidator;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.EmployerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class CreateJobController {

    @FXML private TextField jobTitleField;
    @FXML private TextField locationField;
    @FXML private ComboBox<String> workTypeCombo;
    @FXML private ComboBox<String> jobTypeCombo;
    @FXML private ComboBox<String> categoryCombo;
    @FXML private ComboBox<String> experienceCombo;
    @FXML private TextField minSalaryField;
    @FXML private TextField maxSalaryField;
    @FXML private ComboBox<String> currencyCombo;
    @FXML private ComboBox<String> salaryPeriodCombo;
    @FXML private TextArea descriptionArea;
    @FXML private TextArea requirementsArea;
    @FXML private TextArea benefitsArea;
    @FXML private CheckBox featuredCheck;
    @FXML private CheckBox urgentCheck;
    @FXML private TextField deadlineField;
    @FXML private Label formErrorLabel;

    private final EmployerRepository repository;

    public CreateJobController(EmployerRepository repository) {
        this.repository = repository;
    }

    @FXML
    private void handleCancel() {
        Router.goTo(Screens.EMPLOYER_DASHBOARD);
    }

    @FXML
    private void handleCheckValidation() {
        String error = validateForm();
        if (error == null) {
            showError("All required fields are valid.", false);
        } else {
            showError(error, true);
        }
    }

    @FXML
    private void handleSaveDraft() {
        String error = validateForm();
        if (error != null) {
            showError(error, true);
            return;
        }
        if (repository.getCurrentCompany(currentEmployer()).isEmpty()) {
            showError("Your account is not assigned to a company.", true);
            return;
        }

        Job job = buildJob();

        if (featuredCheck.isSelected()) {
            Router.goTo(Screens.EMPLOYER_PAYMENT, job); // payment screen receives the job
            return;
        }

        Job saved = repository.saveDraft(currentEmployer(), job);
        Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, saved);
    }

    private String validateForm() {
        return FormValidator.validateJob(
                text(jobTitleField),
                text(locationField),
                value(workTypeCombo),
                value(jobTypeCombo),
                value(categoryCombo),
                value(experienceCombo),
                text(minSalaryField),
                text(maxSalaryField),
                value(currencyCombo),
                value(salaryPeriodCombo),
                text(descriptionArea),
                text(requirementsArea)
        );
    }

    private Job buildJob() {
        Job job = new Job();
        job.setTitle(text(jobTitleField));
        job.setLocation(text(locationField));
        job.setWorkType(value(workTypeCombo));
        job.setJobType(value(jobTypeCombo));
        job.setCategory(value(categoryCombo));
        job.setExperienceLevel(value(experienceCombo));
        job.setSalaryMin(new BigDecimal(text(minSalaryField).trim()));
        job.setSalaryMax(new BigDecimal(text(maxSalaryField).trim()));
        job.setSalaryCurrency(value(currencyCombo));
        job.setSalaryPeriod(value(salaryPeriodCombo).toLowerCase());
        job.setDescription(text(descriptionArea));
        job.setRequirements(text(requirementsArea));
        job.setBenefits(text(benefitsArea));
        job.setPostedDate(Instant.now());
        job.setApplicationDeadline(parseDeadline(text(deadlineField)));
        job.setApplicationsCount(0);
        job.setFeatured(featuredCheck.isSelected());
        job.setUrgent(urgentCheck.isSelected());
        job.setRemote("Remote".equalsIgnoreCase(value(workTypeCombo)));
        job.setStatus("DRAFT");
        return job;
    }

    private Instant parseDeadline(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        try {
            LocalDate date = LocalDate.parse(raw.trim(),
                    DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH));
            return date.atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant();
        } catch (DateTimeParseException ignored) {
            return null;
        }
    }

    private User currentEmployer() {
        if (!Router.context().isSignedIn()) {
            return null;
        }
        return Router.context().currentUser();
    }

    private void showError(String message, boolean isError) {
        if (formErrorLabel == null) {
            return;
        }
        formErrorLabel.setText(message);
        formErrorLabel.setStyle(isError
                ? "-fx-text-fill: #DC2626;"
                : "-fx-text-fill: #15803D;");
    }

    private String text(TextField field) {
        return field != null ? field.getText() : "";
    }

    private String text(TextArea area) {
        return area != null ? area.getText() : "";
    }

    private String value(ComboBox<String> combo) {
        String value = combo != null ? combo.getValue() : null;
        return value != null ? value : "";
    }
    public void prefill(Job job) {
        jobTitleField.setText(job.getTitle());
        locationField.setText(job.getLocation());
        workTypeCombo.setValue(job.getWorkType());
        jobTypeCombo.setValue(job.getJobType());
        categoryCombo.setValue(job.getCategory());
        experienceCombo.setValue(job.getExperienceLevel());
        minSalaryField.setText(job.getSalaryMin().toPlainString());
        maxSalaryField.setText(job.getSalaryMax().toPlainString());
        currencyCombo.setValue(job.getSalaryCurrency());
        String p = job.getSalaryPeriod(); // saved in lowercase
        salaryPeriodCombo.setValue(Character.toUpperCase(p.charAt(0)) + p.substring(1));
        descriptionArea.setText(job.getDescription());
        requirementsArea.setText(job.getRequirements());
        benefitsArea.setText(job.getBenefits());
        featuredCheck.setSelected(job.getFeatured());
        urgentCheck.setSelected(job.getUrgent());
        if (job.getApplicationDeadline() != null) {
            deadlineField.setText(DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH)
                    .withZone(ZoneId.systemDefault())
                    .format(job.getApplicationDeadline()));
        }
    }
}
