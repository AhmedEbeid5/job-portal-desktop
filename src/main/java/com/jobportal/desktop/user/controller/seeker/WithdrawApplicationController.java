package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.user.repository.JobApplicationRepository;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class WithdrawApplicationController {

    private final JobApplicationRepository jobApplicationRepository;

    @FXML private Button withdrawBtn;
    @FXML private Button keepBtn;
    @FXML private Label jobLabel;

    private JobApplication application;

    public WithdrawApplicationController(JobApplicationRepository jobApplicationRepository) {
        this.jobApplicationRepository = jobApplicationRepository;
    }

    @FXML
    private void initialize() {
        withdrawBtn.setOnAction(e -> onWithdraw());
        keepBtn.setOnAction(e -> close());
    }

    /** Keeps the dialog's role line in sync with the application that opened it. */
    public void setApplication(JobApplication application) {
        this.application = application;
        if (jobLabel != null && application != null) {
            jobLabel.setText(roleAndCompany(application.getJob()));
        }
    }

    private void onWithdraw() {
        boolean removed = false;
        if (application != null && application.getUser() != null && application.getJob() != null) {
            Long userId = application.getUser().getId();
            Long jobId = application.getJob().getId();
            removed = jobApplicationRepository.withdraw(userId, jobId);
            if (removed) {
                Job job = application.getJob();
                Integer count = job.getApplicationsCount();
                if (count != null && count > 0) {
                    job.setApplicationsCount(count - 1);
                }
            }
        }

        JobApplication withdrawn = application;
        close();
        final boolean wasRemoved = removed;
        Platform.runLater(() -> DialogHelper.show(Screens.APPLICATION_WITHDRAWN,
                (ApplicationWithdrawnController controller) -> {
                    controller.setApplication(withdrawn);
                    controller.setRemoved(wasRemoved);
                }));
    }

    private static String roleAndCompany(Job job) {
        if (job == null) return "—";
        Company company = job.getCompany();
        String title = job.getTitle() == null || job.getTitle().isBlank() ? "Role" : job.getTitle().trim();
        String name = company == null ? null : company.getName();
        return (name == null || name.isBlank()) ? title : title + " · " + name;
    }

    private void close() {
        keepBtn.getScene().getWindow().hide();
    }
}
