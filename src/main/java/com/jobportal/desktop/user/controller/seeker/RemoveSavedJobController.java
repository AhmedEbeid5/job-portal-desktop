package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.config.AppContext;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class RemoveSavedJobController {

    private final AppContext context;

    @FXML private Label jobLabel;
    @FXML private Button removeBtn;
    @FXML private Button cancelBtn;

    private Job job;
    private Runnable onRemoved;

    public RemoveSavedJobController(AppContext context) {
        this.context = context;
    }

    @FXML
    private void initialize() {
        removeBtn.setOnAction(e -> onRemove());
        cancelBtn.setOnAction(e -> close());
    }

    public void setJob(Job job) {
        this.job = job;
        if (jobLabel != null && job != null) {
            jobLabel.setText(roleAndCompany(job));
        }
    }

    public void setOnRemoved(Runnable onRemoved) {
        this.onRemoved = onRemoved;
    }

    private void onRemove() {
        if (job != null && job.getId() != null) {
            context.savedJobs().remove(context.currentUserId(), job.getId());
        }
        close();
        if (onRemoved != null) {
            onRemoved.run();
        }
    }

    private static String roleAndCompany(Job job) {
        if (job == null) return "—";
        Company company = job.getCompany();
        String title = job.getTitle() == null || job.getTitle().isBlank() ? "Role" : job.getTitle().trim();
        String name = company == null ? null : company.getName();
        return (name == null || name.isBlank()) ? title : title + " - " + name;
    }

    private void close() {
        cancelBtn.getScene().getWindow().hide();
    }
}
