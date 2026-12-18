package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;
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

public class JobApplicationCell extends ListCell<JobApplication> {

    private static final DateTimeFormatter APPLIED_FMT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.US).withZone(ZoneId.systemDefault());

    private final Consumer<JobApplication> onView;

    public JobApplicationCell(Consumer<JobApplication> onView) {
        this.onView = onView;
        setPrefWidth(0);
        setStyle("-fx-background-color:transparent; -fx-padding:0 0 20 0;");
    }

    @Override
    protected void updateItem(JobApplication application, boolean empty) {
        super.updateItem(application, empty);
        if (empty || application == null) {
            setGraphic(null);
            setText(null);
            return;
        }

        com.jobportal.desktop.models.Job job = application.getJob();
        com.jobportal.desktop.models.Company company = job == null ? null : job.getCompany();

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

        Label applied = new Label("Applied " + appliedOn(application.getAppliedAt()));
        applied.getStyleClass().add("application-meta");

        Label note = new Label(noteText(application));
        note.getStyleClass().add("application-note");
        note.setWrapText(true);
        note.setMinWidth(0);
        note.setMaxWidth(Double.MAX_VALUE);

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

    private static String roleTitle(com.jobportal.desktop.models.Job job, com.jobportal.desktop.models.Company company) {
        String title = orDash(job == null ? null : job.getTitle());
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
