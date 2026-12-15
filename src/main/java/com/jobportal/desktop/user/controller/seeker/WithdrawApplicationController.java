package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class WithdrawApplicationController {

    @FXML private Button withdrawBtn;
    @FXML private Button keepBtn;
    @FXML private Label jobLabel;

    private JobApplication application;

    @FXML
    private void initialize() {
        withdrawBtn.setOnAction(e -> {
            close();
            Platform.runLater(() -> DialogHelper.show(Screens.APPLICATION_WITHDRAWN,
                    (ApplicationWithdrawnController controller) -> controller.setApplication(application)));
        });
        keepBtn.setOnAction(e -> close());
    }

    /** Keeps the dialog's role line in sync with the application that opened it. */
    public void setApplication(JobApplication application) {
        this.application = application;
        if (jobLabel != null && application != null) {
            jobLabel.setText(roleAndCompany(application.getJob()));
        }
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
