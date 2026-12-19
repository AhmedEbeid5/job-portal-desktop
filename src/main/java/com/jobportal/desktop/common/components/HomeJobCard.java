package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.Job;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;

public class HomeJobCard extends StackPane {
    @FXML private Label companyLabel, newLabel, jobTitle, metaLabel, salaryLabel, postedLabel;
    @FXML private Button saveButton;

    public HomeJobCard() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/components/HomeJobCard.fxml"));
        loader.setController(this);
        try {
            Parent content = loader.load();
            getChildren().add(content);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load job card", e);
        }
    }

    public void setJob(Job job, boolean saved, Runnable onSave, Runnable onView) {
        companyLabel.setText(job.getCompany() == null ? "" : job.getCompany().getName());
        jobTitle.setText(job.getTitle());
        metaLabel.setText(job.getLocation() + " · " + job.getJobType() + " · " + job.getExperienceLevel());
        String currency = job.getSalaryCurrency() == null || job.getSalaryCurrency().isBlank()
                ? "EGP"
                : job.getSalaryCurrency();
        salaryLabel.setText(currency + " " + job.getSalaryMin().intValue() / 1000
                + "k - " + job.getSalaryMax().intValue() / 1000 + "k");

        long days = Duration.between(job.getPostedDate(), Instant.now()).toDays();
        postedLabel.setText(days < 1 ? "Today" : days + "d ago");
        newLabel.setText("NEW");
        newLabel.setVisible(days <= 7);

        saveButton.setOpacity(saved ? 1 : 0.4);
        saveButton.setOnMouseClicked(e -> e.consume());
        saveButton.setOnAction(e -> onSave.run());
        setOnMouseClicked(e -> onView.run());
    }
}