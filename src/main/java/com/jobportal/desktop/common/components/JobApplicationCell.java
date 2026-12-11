package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.OverrunStyle;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Consumer;

public class JobApplicationCell extends ListCell<JobApplication> {

    private static final DateTimeFormatter APPLIED_FMT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.US).withZone(ZoneId.systemDefault());

    private final Consumer<JobApplication> onView;

    private final Label title = new Label();
    private final Label status = new Label();
    private final Label applied = new Label();
    private final Label note = new Label();
    private final VBox card = new VBox(8); // Tighter 8px vertical spacing like Figma

    private JobApplication currentItem;

    public JobApplicationCell(Consumer<JobApplication> onView) {
        this.onView = onView;

        title.getStyleClass().add("application-title");
        title.setTextOverrun(OverrunStyle.ELLIPSIS);
        title.setMinWidth(0);
        title.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(title, Priority.ALWAYS);

        status.getStyleClass().add("application-status");
        status.setMinWidth(Region.USE_PREF_SIZE);

        HBox header = new HBox(16, title, status);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setMinWidth(0);

        applied.getStyleClass().add("application-meta");

        note.getStyleClass().add("application-note");
        note.setWrapText(true);
        note.setMinWidth(0);
        note.setMaxWidth(Double.MAX_VALUE);

        card.getStyleClass().add("application-card");
        card.setMinWidth(0);
        card.setMaxWidth(Double.MAX_VALUE);
        card.getChildren().addAll(header, applied, note);

        // Keep click-to-view behavior on the card itself without the bulky button
        if (onView != null) {
            card.setCursor(Cursor.HAND);
            card.setOnMouseClicked(e -> {
                if (currentItem != null) {
                    onView.accept(currentItem);
                }
            });
        }

        setPrefWidth(0);
        setStyle("-fx-background-color: transparent; -fx-padding: 0 0 16 0;");
    }

    @Override
    protected void updateItem(JobApplication application, boolean empty) {
        super.updateItem(application, empty);
        currentItem = application;

        if (empty || application == null) {
            setGraphic(null);
            setText(null);
            return;
        }

        Job job = application.getJob();
        Company company = job == null ? null : job.getCompany();

        title.setText(roleTitle(job, company));
        status.setText(statusText(application.getStatus()));
        applied.setText("Applied " + appliedOn(application.getAppliedAt()));
        note.setText(noteText(application));

        setGraphic(card);
        setText(null);
    }

    private static String roleTitle(Job job, Company company) {
        String title = orDash(job == null ? null : job.getTitle());
        String name = company == null ? null : company.getName();
        return (name == null || name.isBlank()) ? title : title + " · " + name;
    }

    private static String statusText(String status) {
        return (status == null || status.isBlank()) ? "—" : status.trim().toUpperCase(Locale.ROOT);
    }

    private static String appliedOn(Instant appliedAt) {
        return appliedAt == null ? "—" : APPLIED_FMT.format(appliedAt);
    }

    private static String noteText(JobApplication application) {
        String notes = application.getNotes();
        return (notes == null || notes.isBlank())
                ? "Your application has been received."
                : "Employer note: " + notes.trim();
    }

    private static String orDash(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }
}