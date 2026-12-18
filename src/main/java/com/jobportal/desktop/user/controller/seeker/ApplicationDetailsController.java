package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ApplicationDetailsController {

    private static final DateTimeFormatter APPLIED_FMT =
            DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.US).withZone(ZoneId.systemDefault());

    @FXML private Button browseJobsBtn;
    @FXML private Button withdrawBtn;
    @FXML private Button viewJobBtn;
    @FXML private VBox v1;
    @FXML private VBox v2;
    @FXML private Label jobNamelabel;
    @FXML private Label statusLabel;
    @FXML private Label jobTitleLabel;
    @FXML private Label appliedLabel;
    @FXML private Label notesLabel;
    @FXML private Label coverLetterLabel;
    @FXML private Label resumeLabel;

    private JobApplication application;

    @FXML
    private void initialize() {
        browseJobsBtn.setOnAction(e -> Router.goTo(Screens.SEEKER_PROFILE_EDIT));
        if (viewJobBtn != null) {
            viewJobBtn.setOnAction(e -> openJob());
        }

        if (Router.getData() instanceof JobApplication selected) {
            showApplication(selected);
        } else {
            showEmptyState();
        }
    }

    private void showApplication(JobApplication selected) {
        application = selected;

        if (jobNamelabel != null) {
            jobNamelabel.setText(roleAndCompany(selected.getJob()));
        }
        statusLabel.setText(statusText(selected.getStatus()));
        jobTitleLabel.setText(roleAndCompany(selected.getJob()));
        appliedLabel.setText("Applied " + appliedOn(selected.getAppliedAt())
                + " · " + userName(selected.getUser()));
        notesLabel.setText(fallback(selected.getNotes(), "Your application has been received."));
        coverLetterLabel.setText(fallback(selected.getCoverLetter(), "Not provided"));
        resumeLabel.setText("Resume: " + resumeName(selected.getUser()));

        withdrawBtn.setOnAction(e -> DialogHelper.show(Screens.WITHDRAW_APPLICATION,
                (WithdrawApplicationController controller) -> controller.setApplication(application)));

        show(v2);
    }

    private void openJob() {
        if (application != null && application.getJob() != null) {
            Router.goTo(Screens.JOB_DETAILS, application.getJob());
        } else {
            Router.goTo(Screens.FIND_JOBS);
        }
    }

    /**
     * Called by the withdrawn dialog's Done button. The page stays on
     * application-details.fxml, the record card (v2) disappears and the
     * "no current application" card (v1) is shown instead.
     */
    public void showWithdrawn(JobApplication withdrawn) {
        if (withdrawn != null && jobNamelabel != null) {
            jobNamelabel.setText(roleAndCompany(withdrawn.getJob()));
        }
        application = null;
        show(v1);
    }

    private void showEmptyState() {
        application = null;
        if (jobNamelabel != null) {
            jobNamelabel.setText("No application selected");
        }
        show(v1);
    }

    /** Exactly one of the two cards is visible and takes layout space. */
    private void show(VBox visibleCard) {
        v1.setVisible(visibleCard == v1);
        v1.setManaged(v1.isVisible());
        v2.setVisible(visibleCard == v2);
        v2.setManaged(v2.isVisible());
    }

    private static String roleAndCompany(Job job) {
        String title = fallback(job == null ? null : job.getTitle(), "Role");
        Company company = job == null ? null : job.getCompany();
        String name = company == null ? null : company.getName();
        return (name == null || name.isBlank()) ? title : title + " · " + name;
    }

    private static String statusText(String status) {
        if (status == null || status.isBlank()) return "—";
        try {
            return JobApplicationStatus.valueOf(status.trim().toUpperCase(Locale.ROOT)).name();
        } catch (IllegalArgumentException ex) {
            return status.trim().toUpperCase(Locale.ROOT);
        }
    }

    private static String appliedOn(Instant appliedAt) {
        return appliedAt == null ? "—" : APPLIED_FMT.format(appliedAt);
    }

    private static String userName(User user) {
        return fallback(user == null ? null : user.getName(), "—");
    }

    private static String resumeName(User user) {
        Profile profile = user == null ? null : user.getProfile();
        return fallback(profile == null ? null : profile.getResumeName(), "Not provided");
    }

    private static String fallback(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value.trim();
    }
}
