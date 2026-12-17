package com.jobportal.desktop.common.components;

import com.jobportal.desktop.config.ThemeConfig;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.OverrunStyle;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.function.Consumer;

/**
 * Card for the seeker "My applications" list (Figma 27:418).
 * Card: white, 16 radius, #e1e7f0 border, 24 padding, 16 inner gap, 20 gap between cards.
 */
public class JobApplicationCell extends ListCell<JobApplication> {

    private static final DateTimeFormatter APPLIED_FMT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.US).withZone(ZoneId.systemDefault());

    private final Consumer<JobApplication> onView;

    public JobApplicationCell(Consumer<JobApplication> onView) {
        this.onView = onView;
        setPrefWidth(0);
        setStyle(ThemeConfig.STYLE_APPLICATION_CELL);
    }

    @Override
    protected void updateItem(JobApplication application, boolean empty) {
        super.updateItem(application, empty);
        if (empty || application == null) {
            setGraphic(null);
            setText(null);
            return;
        }

        Job job = application.getJob();
        Company company = job == null ? null : job.getCompany();

        // ---- Header: role · company + status ----
        Label title = new Label(roleTitle(job, company));
        title.getStyleClass().add("application-title");
        title.setTextOverrun(OverrunStyle.ELLIPSIS);
        title.setMinWidth(0);
        title.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(title, Priority.ALWAYS);

        Label status = new Label(statusText(application.getStatus()));
        status.getStyleClass().add("application-status");

        HBox header = new HBox(16, title, status);
        header.setAlignment(Pos.TOP_LEFT);
        header.setMinWidth(0);

        // ---- Applied date ----
        Label applied = new Label("Applied " + appliedOn(application.getAppliedAt()));
        applied.getStyleClass().add("application-meta");

        // ---- Employer note (or the default received message) ----
        Label note = new Label(noteText(application));
        note.getStyleClass().add("application-note");
        note.setWrapText(true);
        note.setMinWidth(0);
        note.setMaxWidth(Double.MAX_VALUE);

        // ---- Action ----
        Button view = new Button("View application");
        view.getStyleClass().add("btn-application");
        view.setOnAction(e -> onView.accept(application));

        VBox card = new VBox(16, header, applied, note, view);
        card.getStyleClass().add("application-card");
        card.prefWidthProperty().bind(widthProperty().subtract(2));
        card.setMinWidth(0);

        setGraphic(card);
        setText(null);
    }

    private static String roleTitle(Job job, Company company) {
        String title = orDash(job == null ? null : job.getTitle());
        String name = company == null ? null : company.getName();
        return (name == null || name.isBlank()) ? title : title + " · " + name;
    }

    /** Figma shows the raw status, upper-cased: PENDING, IN_REVIEW, … */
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
