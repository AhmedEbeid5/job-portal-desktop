package com.jobportal.desktop.common.components;

import com.jobportal.desktop.config.ThemeConfig;
import com.jobportal.desktop.models.Job;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DiscoverJobCard extends StackPane {
    private static final DateTimeFormatter CLOSES_FMT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.US).withZone(ZoneId.systemDefault());
    private static final int DESCRIPTION_LIMIT = 140;

    @FXML private Label companyLabel, jobTitle, metaLabel, salaryLabel, salaryUnit,
            descriptionLabel, applicationsCount, closesLabel;
    @FXML private HBox badgesRow;
    @FXML private Button viewDetailsButton, saveButton;

    public DiscoverJobCard() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/components/JobCard.fxml"));
        loader.setController(this);
        try {
            Parent content = loader.load();
            getChildren().add(content);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load job card", e);
        }
    }

    public void setJob(Job job, boolean saved, Runnable onView, Runnable onSave) {
        companyLabel.setText(job.getCompany() == null ? "" : job.getCompany().getName());
        jobTitle.setText(job.getTitle());
        metaLabel.setText(job.getWorkType() + " · " + job.getJobType() + " · "
                + job.getCategory() + " · " + job.getExperienceLevel());

        // change this
        salaryLabel.setText(String.format("%,d - %,d", job.getSalaryMin().intValue(), job.getSalaryMax().intValue()));
        salaryUnit.setText(job.getSalaryCurrency() + " / " + job.getSalaryPeriod());

        descriptionLabel.setText(shorten(job.getDescription()));
        applicationsCount.setText(String.valueOf(job.getApplicationsCount()));
        if (job.getApplicationDeadline() == null) {
            closesLabel.setText("");
        } else {
            closesLabel.setText("· Closes " + CLOSES_FMT.format(job.getApplicationDeadline()));
        }

        showBadges(job);

        saveButton.setText(saved ? "Saved" : "Save job");
        saveButton.setOnAction(e -> onSave.run());
        viewDetailsButton.setOnAction(e -> onView.run());
    }

    private void showBadges(Job job) {
        badgesRow.getChildren().clear();
        if ("ACTIVE".equals(job.getStatus())) {
            addBadge("ACTIVE", ThemeConfig.BADGE_ACTIVE);
        }
        if ("CLOSED".equals(job.getStatus())) {
            addBadge("CLOSED", "badge-closed");
        }
        if (Boolean.TRUE.equals(job.getFeatured())) {
            addBadge("FEATURED", "badge-info");
        }
        if (Boolean.TRUE.equals(job.getUrgent())) {
            addBadge("URGENT", "badge-urgent");
        }
        if (Boolean.TRUE.equals(job.getRemote())) {
            addBadge("REMOTE", "badge-info");
        }
    }

    private void addBadge(String text, String styleClass) {
        Label badge = new Label(text);
        badge.getStyleClass().add(styleClass);
        badgesRow.getChildren().add(badge);
    }

    private String shorten(String text) {
        if (text == null) return "";
        if (text.length() <= DESCRIPTION_LIMIT) return text;
        return text.substring(0, DESCRIPTION_LIMIT).trim() + "…";
    }
}