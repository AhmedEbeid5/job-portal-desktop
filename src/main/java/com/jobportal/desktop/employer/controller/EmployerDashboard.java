package com.jobportal.desktop.employer.controller;

import static com.jobportal.desktop.common.navigation.Screens.*;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.models.Job;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class EmployerDashboard {

    @FXML
    private ListView<Job> jobsListView;

    @FXML
    private Button active_job;

    @FXML
    private Button draft_job;

    @FXML
    private Button closed_job;

    @FXML
    private Button create_job;

    // Shared in-memory store until connected to your backend/DB repository
    private static final List<Job> COMPANY_JOBS = new ArrayList<>();

    private final ObservableList<Job> jobs = FXCollections.observableArrayList();

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH)
                    .withZone(ZoneId.systemDefault());

    @FXML
    public void initialize() {
        jobsListView.setItems(jobs);

        jobsListView.setCellFactory(lv -> new ListCell<>() {
            private final GridPane rowCard = createRowCard(lv);
            private final Label titleLabel = new Label();
            private final Label subtitleLabel = new Label();
            private final Label statusLabel = new Label();
            private final Label applicantsLabel = new Label();
            private final Label postedLabel = new Label();
            private final Button manageButton = new Button("Manage job");

            {
                titleLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 16));
                titleLabel.setTextFill(javafx.scene.paint.Color.web("#0F172A"));

                subtitleLabel.setFont(Font.font("Calibri", 13));
                subtitleLabel.setTextFill(javafx.scene.paint.Color.web("#64748B"));

                VBox jobInfoBox = new VBox(2, titleLabel, subtitleLabel);
                jobInfoBox.setAlignment(Pos.CENTER_LEFT);

                statusLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 13));
                statusLabel.setTextFill(javafx.scene.paint.Color.web("#2563EB"));
                statusLabel.setAlignment(Pos.CENTER_LEFT);

                applicantsLabel.setFont(Font.font("Calibri", 14));
                applicantsLabel.setTextFill(javafx.scene.paint.Color.web("#0F172A"));
                applicantsLabel.setAlignment(Pos.CENTER_LEFT);

                postedLabel.setFont(Font.font("Calibri", 14));
                postedLabel.setTextFill(javafx.scene.paint.Color.web("#64748B"));
                postedLabel.setAlignment(Pos.CENTER_LEFT);

                var btnCss = getClass().getResource("/styles/button-style2.css");
                if (btnCss != null) {
                    manageButton.getStylesheets().add(btnCss.toExternalForm());
                }
                manageButton.getStyleClass().add("btn-primary");

                GridPane.setHalignment(jobInfoBox, HPos.LEFT);
                GridPane.setHalignment(statusLabel, HPos.LEFT);
                GridPane.setHalignment(applicantsLabel, HPos.LEFT);
                GridPane.setHalignment(postedLabel, HPos.LEFT);
                GridPane.setHalignment(manageButton, HPos.RIGHT);

                rowCard.add(jobInfoBox, 0, 0);
                rowCard.add(statusLabel, 1, 0);
                rowCard.add(applicantsLabel, 2, 0);
                rowCard.add(postedLabel, 3, 0);
                rowCard.add(manageButton, 4, 0);

                manageButton.setOnAction(e -> {
                    Job current = getItem();
                    if (current != null) {
                        onManageJob(current);
                    }
                });

                setStyle("-fx-background-color: transparent; -fx-padding: 0 0 10 0;");
            }

            private GridPane createRowCard(ListView<Job> lv) {
                GridPane grid = new GridPane();
                grid.setAlignment(Pos.CENTER_LEFT);
                grid.setMinHeight(76.0);
                grid.setPrefHeight(76.0);
                grid.prefWidthProperty().bind(lv.widthProperty().subtract(16.0));
                grid.setPadding(new Insets(14, 24, 14, 24));
                grid.setStyle(
                        "-fx-background-color: #FFFFFF;" +
                                "-fx-border-color: #E2E8F0;" +
                                "-fx-border-width: 1;" +
                                "-fx-border-radius: 6;" +
                                "-fx-background-radius: 6;"
                );

                ColumnConstraints col0 = new ColumnConstraints();
                col0.setPercentWidth(34);
                col0.setHalignment(HPos.LEFT);

                ColumnConstraints col1 = new ColumnConstraints();
                col1.setPercentWidth(16);
                col1.setHalignment(HPos.LEFT);

                ColumnConstraints col2 = new ColumnConstraints();
                col2.setPercentWidth(16);
                col2.setHalignment(HPos.LEFT);

                ColumnConstraints col3 = new ColumnConstraints();
                col3.setPercentWidth(16);
                col3.setHalignment(HPos.LEFT);

                ColumnConstraints col4 = new ColumnConstraints();
                col4.setPercentWidth(18);
                col4.setHalignment(HPos.RIGHT);

                grid.getColumnConstraints().addAll(col0, col1, col2, col3, col4);
                return grid;
            }

            @Override
            protected void updateItem(Job job, boolean empty) {
                super.updateItem(job, empty);
                if (empty || job == null) {
                    setGraphic(null);
                } else {
                    titleLabel.setText(job.getTitle() != null ? job.getTitle() : "");

                    String mode = Boolean.TRUE.equals(job.getRemote()) ? "Remote" : safe(job.getWorkType());
                    String type = safe(job.getJobType());
                    String separator = (!mode.isBlank() && !type.isBlank()) ? " · " : "";
                    subtitleLabel.setText(mode + separator + type);

                    statusLabel.setText(job.getStatus() != null ? job.getStatus().toUpperCase(Locale.ROOT) : "");
                    applicantsLabel.setText(String.valueOf(job.getApplicationsCount() != null ? job.getApplicationsCount() : 0));
                    postedLabel.setText(job.getPostedDate() != null ? DATE_FORMATTER.format(job.getPostedDate()) : "");

                    setGraphic(rowCard);
                }
            }

            private String safe(String value) {
                return value != null ? value : "";
            }
        });

        // If navigated here with a newly saved Job via Router.goTo(EMPLOYER_DASHBOARD, newJob)
        Object navData = Router.getData();
        if (navData instanceof Job newJob && !COMPANY_JOBS.contains(newJob)) {
            COMPANY_JOBS.add(newJob);

        }

        // Seed 1 sample job if empty so you can verify rendering immediately
        if (COMPANY_JOBS.isEmpty()) {
            Job sampleJob = new Job();
            sampleJob.setTitle("Product designer — New role");
            sampleJob.setWorkType("Hybrid");
            sampleJob.setJobType("Full-time");
            sampleJob.setRemote(false);
            sampleJob.setStatus("DRAFT");
            sampleJob.setApplicationsCount(0);
            sampleJob.setPostedDate(Instant.now());
            COMPANY_JOBS.add(sampleJob);
        }
        jobs.setAll(COMPANY_JOBS);

    }

    @FXML
    public void handleCreateJob() {
        Router.goTo(EMPLOYER_CREATE_JOB);
    }

    public void addJobCard(Job job) {
        if (job != null) {
            COMPANY_JOBS.add(job);
            jobs.add(job);
        }
    }

    public void setJobs(Iterable<Job> jobList) {
        COMPANY_JOBS.clear();
        jobs.clear();
        for (Job job : jobList) {
            COMPANY_JOBS.add(job);
            jobs.add(job);
        }
    }

    private void onManageJob(Job job) {
        // Passes the clicked Job to NewJobOverviewController via Router.getData()
        Router.goTo(EMPLOYER_JOB_OVERVIEW, job);
    }
}