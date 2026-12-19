package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.config.ThemeConfig;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.user.repository.JobSeekerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class JobDetailsController {
    private static final DateTimeFormatter DEADLINE_FMT =
            DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.US).withZone(ZoneId.systemDefault());

    private final JobSeekerRepository repository;

    @FXML private Label jobTitle, jobMeta, aboutText, salaryLabel, salaryUnit, companyLabel,
            workTypeLabel, jobTypeLabel, experienceLabel, applicationsCount, deadlineLabel;
    @FXML private VBox requirementsList, benefitsList;
    @FXML private HBox badgesRow;
    @FXML private Button applyButton, saveButton, backButton, browseOpenButton;

    private Job job;

    public JobDetailsController(JobSeekerRepository repository) {
        this.repository = repository;
    }

    @FXML
    private void initialize() {
        backButton.setOnAction(e -> Router.goTo(Screens.FIND_JOBS));

        // the closed-job screen has this button instead of Apply / Save
        if (browseOpenButton != null) {
            browseOpenButton.setOnAction(e -> Router.goTo(Screens.FIND_JOBS));
        }

        // FindJobsController passes the clicked Job through Router.
        if (Router.getData() instanceof Job selected) {
            showJob(selected);
        } else {
            jobTitle.setText("No job selected");
            if (applyButton != null) {
                applyButton.setDisable(true);
                saveButton.setDisable(true);
            }
        }
    }

    private void showJob(Job selected) {
        job = selected;
        String company = job.getCompany() == null ? "" : job.getCompany().getName();

        jobTitle.setText(job.getTitle());
        jobMeta.setText(company + " · " + job.getWorkType() + " · " + job.getJobType());
        aboutText.setText(job.getDescription());
        fillBullets(requirementsList, job.getRequirements());
        fillBullets(benefitsList, job.getBenefits());

        showBadges();
        salaryLabel.setText(String.format("%,d - %,d", job.getSalaryMin().intValue(), job.getSalaryMax().intValue()));
        String currency = job.getSalaryCurrency() == null || job.getSalaryCurrency().isBlank()
                ? "EGP"
                : job.getSalaryCurrency();
        salaryUnit.setText(currency + " / " + job.getSalaryPeriod());
        companyLabel.setText(company);
        workTypeLabel.setText(job.getLocation() + " · " + job.getWorkType() + " work type");
        jobTypeLabel.setText(job.getJobType() + " · " + job.getCategory());
        experienceLabel.setText(job.getExperienceLevel() + " experience");
        applicationsCount.setText(String.valueOf(job.getApplicationsCount()));

        // only on the open-job screen
        if (applyButton != null) {
            if (job.getApplicationDeadline() == null) {
                deadlineLabel.setText("");
            } else {
                deadlineLabel.setText("Application deadline: " + DEADLINE_FMT.format(job.getApplicationDeadline()));
            }
            applyButton.setOnAction(e -> onApply());
            saveButton.setOnAction(e -> onSave());
            showSaveText();
        }
    }

    private void showBadges() {
        badgesRow.getChildren().clear();
        if ("ACTIVE".equals(job.getStatus())) {
            addBadge("ACTIVE", ThemeConfig.BADGE_ACTIVE);
        }
        if ("CLOSED".equals(job.getStatus())) {
            addBadge("CLOSED", "badge-closed");
        }
        if (Boolean.TRUE.equals(job.getUrgent())) {
            addBadge("URGENT", "badge-urgent");
        }
    }

    private void addBadge(String text, String styleClass) {
        Label badge = new Label(text);
        badge.getStyleClass().add(styleClass);
        badgesRow.getChildren().add(badge);
    }

    private void fillBullets(VBox box, String text) {
        box.getChildren().clear();
        for (String line : toLines(text)) {
            Label bullet = new Label("• " + line);
            bullet.getStyleClass().add("muted");
            bullet.setWrapText(true);
            box.getChildren().add(bullet);
        }
    }

    // Some jobs store a plain sentence, others a list like ["Figma", "Prototyping"].
    private List<String> toLines(String text) {
        List<String> lines = new ArrayList<>();
        if (text == null || text.isBlank()) return lines;

        String cleaned = text.trim();
        if (cleaned.startsWith("[") && cleaned.endsWith("]")) {
            cleaned = cleaned.substring(1, cleaned.length() - 1);
            for (String part : cleaned.split(",")) {
                String item = part.replace("\"", "").trim();
                if (!item.isEmpty()) lines.add(item);
            }
        } else {
            lines.add(cleaned);
        }
        return lines;
    }

    private void onApply() {
        if (!Router.context().isSignedIn()) {
            Router.goTo(Screens.SIGN_IN);
            return;
        }

        JobApplication existing = repository.findApplication(Router.context().currentUser(), job);
        if (existing != null) {
            DialogHelper.show(Screens.ALREADY_APPLIED_DIALOG,
                    (AlreadyAppliedController  controller) -> controller.setApplication(existing));
            return;
        }

        DialogHelper.show(Screens.APPLY_DIALOG,
                (ApplyToJobController controller) -> controller.setJob(job));
    }

    private void onSave() {
        if (!Router.context().isSignedIn()) {
            Router.goTo(Screens.SIGN_IN);
            return;
        }
        repository.toggleSaved(Router.context().currentUser(), job);
        showSaveText();
    }

    private void showSaveText() {
        boolean saved = Router.context().isSignedIn()
                && repository.isSaved(Router.context().currentUser(), job);
        saveButton.setText(saved ? "Saved" : "Save job");
    }
}