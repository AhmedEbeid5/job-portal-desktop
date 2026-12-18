package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.EmployerRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class JobOverview {

    @FXML
    private Label pageTitleLabel;

    @FXML
    private Label breadcrumbSubtitleLabel;

    @FXML
    private HBox statusBannerPane;

    @FXML
    private Label statusBannerLabel;

    @FXML
    private Label jobTitleCardLabel;

    @FXML
    private Label jobMetaLabel;

    @FXML
    private Label status;

    @FXML
    private Label applicantsCountLabel;

    @FXML
    private Label salaryValueLabel;

    @FXML
    private Label deadlineValueLabel;

    @FXML
    private Label aboutRoleLabel;

    @FXML
    private Label experienceLabel;

    @FXML
    private Label requirementsLabel;

    @FXML
    private Label benefitsLabel;

    @FXML
    private Label manageNoteLabel;


    private final EmployerRepository repository;

    private Job currentJob;
    private String currentStatus = "DRAFT";

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH)
                    .withZone(ZoneId.systemDefault());

    private static final String BANNER_BLUE_STYLE =
            "-fx-background-color: #EBF1FF; -fx-background-radius: 8.0; -fx-border-color: #DBE6FF; -fx-border-radius: 8.0;";

    private static final String BANNER_RED_STYLE =
            "-fx-background-color: #FEF2F2; -fx-background-radius: 8.0; -fx-border-color: #FECACA; -fx-border-radius: 8.0;";

    public JobOverview(EmployerRepository repository) {
        this.repository = repository;
    }

    @FXML
    public void initialize() {
        Object data = Router.getData();
        if (!(data instanceof Job incoming)) {
            showBlankState();
            renderStatus("DRAFT");
            return;
        }

        Optional<Job> found = Optional.empty();
        if (incoming.getId() != null) {
            found = repository.findJobById(currentEmployer(), incoming.getId());
        }
        setJob(found.isPresent() ? found.get() : incoming);
    }

    public void setJob(Job job) {
        this.currentJob = job;
        if (job == null) {
            showBlankState();
            renderStatus("DRAFT");
            return;
        }

        String title = job.getTitle() != null && !job.getTitle().isBlank()
                ? job.getTitle()
                : "Untitled job";
        String company = companyName(job);
        String modeText = Boolean.TRUE.equals(job.getRemote()) ? "Remote" : job.getWorkType();

        pageTitleLabel.setText(title);
        breadcrumbSubtitleLabel.setText(company + " · Job overview");
        jobTitleCardLabel.setText(title);
        jobMetaLabel.setText(buildDotSeparated(company, modeText, job.getJobType()));

        int applicants = 0;
        if (job.getId() != null) {
            applicants = repository.getApplicants(currentEmployer(), job).size();
        }
        applicantsCountLabel.setText(String.valueOf(applicants));
        salaryValueLabel.setText(formatSalary(job));
        deadlineValueLabel.setText(formatDeadline(job.getApplicationDeadline()));

        String description = job.getDescription();
        if (description != null && !description.isBlank()) {
            aboutRoleLabel.setText(description);
        }

        String experience = job.getExperienceLevel();
        String expLine = buildDotSeparated(
                job.getCategory(),
                experience != null && !experience.isBlank() ? experience + " experience" : null
        );
        if (!expLine.isEmpty()) {
            experienceLabel.setText(expLine);
        }

        String requirements = job.getRequirements();
        if (requirements != null && !requirements.isBlank()) {
            requirementsLabel.setText("Requirements:\n" + toLines(requirements));
        }

        String benefits = job.getBenefits();
        if (benefits != null && !benefits.isBlank()) {
            benefitsLabel.setText("Benefits:\n" + toLines(benefits));
        }

        manageNoteLabel.setText(
                "Status changes preserve all existing applications. You can only manage jobs assigned to " + company + "."
        );

        String jobStatus = job.getStatus();
        renderStatus(jobStatus != null && !jobStatus.isBlank() ? jobStatus : "DRAFT");

    }

    private void showBlankState() {
        String company = currentCompanyName();
        pageTitleLabel.setText("New job draft");
        breadcrumbSubtitleLabel.setText(company + " · Job overview");
        jobTitleCardLabel.setText("New job draft");
        jobMetaLabel.setText(company);
        applicantsCountLabel.setText("0");
        salaryValueLabel.setText("Not specified");
        deadlineValueLabel.setText("No deadline");
        aboutRoleLabel.setText("Save a draft from Create job to see its details here.");
        experienceLabel.setText("");
        requirementsLabel.setText("");
        benefitsLabel.setText("");
        manageNoteLabel.setText("Status changes preserve all existing applications.");
    }

    private void renderStatus(String newStatus) {
        String normalized = newStatus.trim().toUpperCase(Locale.ROOT);
        currentStatus = normalized;
        status.setText(normalized);

        switch (normalized) {
            case "ACTIVE" -> {
                statusBannerPane.setStyle(BANNER_BLUE_STYLE);
                status.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setText("Your job is live and accepting applications.");
            }
            case "CLOSED" -> {
                statusBannerPane.setStyle(BANNER_RED_STYLE);
                status.setTextFill(Color.web("#DC2626"));
                statusBannerLabel.setTextFill(Color.web("#DC2626"));
                statusBannerLabel.setText("Your job is closed and not accepting applications.");
            }
            default -> {
                statusBannerPane.setStyle(BANNER_BLUE_STYLE);
                status.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setText("Your job is private, activate it when you are ready.");
            }
        }
    }

    @FXML
    public void handleReviewApplicants() {
        if (currentJob != null) {
            Router.goTo(Screens.EMPLOYER_JOB_APPLICANTS, currentJob);
        } else {
            Router.goTo(Screens.EMPLOYER_JOB_APPLICANTS);
        }
    }

    @FXML
    public void handleActivate() {
        updateStatus("ACTIVE");
    }

    @FXML
    public void handleCloseJob() {
        updateStatus("CLOSED");
    }

    @FXML
    public void handleMoveToDraft() {
        updateStatus("DRAFT");
    }

    @FXML
    public void handleBackToCompanyJobs() {
        Router.goTo(Screens.EMPLOYER_DASHBOARD);
    }

    private void updateStatus(String newStatus) {
        if (currentJob == null || currentJob.getId() == null) {
            return;
        }
        Optional<Job> updated = repository.updateJobStatus(currentEmployer(), currentJob.getId(), newStatus);
        if (updated.isPresent()) {
            currentJob = updated.get();
            renderStatus(currentJob.getStatus());
        }
    }

    private String formatSalary(Job job) {
        BigDecimal min = job.getSalaryMin();
        BigDecimal max = job.getSalaryMax();
        String currency = job.getSalaryCurrency() != null && !job.getSalaryCurrency().isBlank() ? job.getSalaryCurrency() : "EGP";
        String period = job.getSalaryPeriod() != null && !job.getSalaryPeriod().isBlank()
                ? job.getSalaryPeriod().toLowerCase(Locale.ROOT)
                : "year";

        NumberFormat nf = NumberFormat.getIntegerInstance(Locale.US);
        if (min != null && max != null) {
            return currency + " " + nf.format(min.longValue()) + " - " + nf.format(max.longValue()) + " / " + period;
        }
        if (min != null) {
            return currency + " " + nf.format(min.longValue()) + " / " + period;
        }
        return "Not specified";
    }

    private String formatDeadline(Instant deadline) {
        return deadline != null ? DATE_FORMATTER.format(deadline) : "No deadline";
    }

    private String buildDotSeparated(String... parts) {
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (part != null && !part.isBlank()) {
                if (!sb.isEmpty()) {
                    sb.append(" · ");
                }
                sb.append(part.trim());
            }
        }
        return sb.toString();
    }

    private String companyName(Job job) {
        if (job.getCompany() != null && job.getCompany().getName() != null && !job.getCompany().getName().isBlank()) {
            return job.getCompany().getName();
        }
        return currentCompanyName();
    }

    private String currentCompanyName() {
        Optional<com.jobportal.desktop.models.Company> company = repository.getCurrentCompany(currentEmployer());
        if (company.isPresent() && company.get().getName() != null && !company.get().getName().isBlank()) {
            return company.get().getName();
        }
        return "your company";
    }

    private User currentEmployer() {
        if (!Router.context().isSignedIn()) {
            return null;
        }
        return Router.context().currentUser();
    }
    // Some jobs store a plain sentence, others a list like ["Figma", "Prototyping"].
    private String toLines(String text) {
        return text.replace("[", "").replace("]", "").replace("\"", "").replace(", ", "\n").trim();
    }
}
