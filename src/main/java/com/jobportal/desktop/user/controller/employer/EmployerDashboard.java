package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.EmployerRepository;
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
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import static com.jobportal.desktop.common.navigation.Screens.EMPLOYER_CREATE_JOB;
import static com.jobportal.desktop.common.navigation.Screens.EMPLOYER_JOB_OVERVIEW;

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
    private Label dashboardSubtitleLabel;

    @FXML
    private Label companyNameHeadingLabel;

    @FXML
    private Label companyNameLabel;

    @FXML
    private Label publishedJobsLabel;

    @FXML
    private Label totalApplicantsLabel;

    @FXML
    private Label companyAccessLabel;

    @FXML
    private Label jobsBelongingLabel;

    private final EmployerRepository repository;

    private final List<Job> allJobs = new ArrayList<>();
    private final ObservableList<Job> jobs = FXCollections.observableArrayList();

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH)
                    .withZone(ZoneId.systemDefault());

    public EmployerDashboard(EmployerRepository repository) {
        this.repository = repository;
    }

    @FXML
    public void initialize() {
        jobsListView.setItems(jobs);
        configureListCellFactory();

        User employer = currentEmployer();
        String companyName = "your company";
        Optional<Company> company = repository.getCurrentCompany(employer);
        if (company.isPresent() && company.get().getName() != null && !company.get().getName().isBlank()) {
            companyName = company.get().getName();
        }

        dashboardSubtitleLabel.setText(companyName + " - manage jobs belonging to your company");
        companyNameHeadingLabel.setText(companyName);
        companyNameLabel.setText(companyName);
        companyAccessLabel.setText("Assigned by Admin");
        jobsBelongingLabel.setText("Jobs belonging to " + companyName);

        allJobs.clear();
        allJobs.addAll(repository.getCompanyJobs(employer));
        showJobs(null);
    }

    private void configureListCellFactory() {
        jobsListView.setCellFactory(lv -> new ListCell<>() {
            private final GridPane rowCard = createRowCard(lv);
            private final Label titleLabel = new Label();
            private final Label subtitleLabel = new Label();
            private final Label statusLabel = new Label();
            private final Label applicantsLabel = new Label();
            private final Label postedLabel = new Label();
            private final Button manageButton = new Button("Manage job");

            {
                titleLabel.setFont(Font.font("Inter 24pt SemiBold", 16));
                titleLabel.setTextFill(Color.web("#0F172A"));

                subtitleLabel.setFont(Font.font("Inter 24pt", 13));
                subtitleLabel.setTextFill(Color.web("#64748B"));

                VBox jobInfoBox = new VBox(2, titleLabel, subtitleLabel);
                jobInfoBox.setAlignment(Pos.CENTER_LEFT);

                statusLabel.setFont(Font.font("Inter 24pt SemiBold", 13));
                statusLabel.setTextFill(Color.web("#2563EB"));
                statusLabel.setAlignment(Pos.CENTER_LEFT);

                applicantsLabel.setFont(Font.font("Inter 24pt", 14));
                applicantsLabel.setTextFill(Color.web("#0F172A"));
                applicantsLabel.setAlignment(Pos.CENTER_LEFT);

                postedLabel.setFont(Font.font("Inter 24pt", 14));
                postedLabel.setTextFill(Color.web("#64748B"));
                postedLabel.setAlignment(Pos.CENTER_LEFT);
                manageButton.getStyleClass().add("btn-outline");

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

            private GridPane createRowCard(ListView<Job> listView) {
                GridPane grid = new GridPane();
                grid.setAlignment(Pos.CENTER_LEFT);
                grid.setMinHeight(76.0);
                grid.setPrefHeight(76.0);
                grid.prefWidthProperty().bind(listView.widthProperty().subtract(16.0));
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
                    return;
                }

                titleLabel.setText(job.getTitle());

                String mode = job.getWorkType();
                String type = job.getJobType();
                boolean hasMode = mode != null && !mode.isBlank();
                boolean hasType = type != null && !type.isBlank();
                subtitleLabel.setText((hasMode ? mode : "")
                        + (hasMode && hasType ? " · " : "")
                        + (hasType ? type : ""));

                statusLabel.setText(job.getStatus() != null ? job.getStatus().toUpperCase(Locale.ROOT) : "");
                applicantsLabel.setText(String.valueOf(applicantsCount(job)));
                postedLabel.setText(job.getPostedDate() != null ? DATE_FORMATTER.format(job.getPostedDate()) : "");

                setGraphic(rowCard);
            }
        });
    }

    @FXML
    public void handleCreateJob() {
        Router.goTo(EMPLOYER_CREATE_JOB);
    }

    @FXML
    public void handleActiveJobs() {
        showJobs("ACTIVE");
    }

    @FXML
    public void handleDraftJobs() {
        showJobs("DRAFT");
    }

    @FXML
    public void handleClosedJobs() {
        showJobs("CLOSED");
    }

    private void showJobs(String status) {
        jobs.clear();
        for (Job job : allJobs) {
            if (status == null || status.equalsIgnoreCase(job.getStatus())) {
                jobs.add(job);
            }
        }
        refreshStats();
        highlightFilter(status);
    }

    private void refreshStats() {
        int published = 0;
        int applicants = 0;
        for (Job job : allJobs) {
            if ("ACTIVE".equalsIgnoreCase(job.getStatus())) {
                published++;
            }
            applicants += applicantsCount(job);
        }
        publishedJobsLabel.setText(String.valueOf(published));
        totalApplicantsLabel.setText(String.valueOf(applicants));
    }

    private void highlightFilter(String status) {
        active_job.setStyle("ACTIVE".equals(status) ? "-fx-background-color: #DBEAFE;" : "");
        draft_job.setStyle("DRAFT".equals(status) ? "-fx-background-color: #DBEAFE;" : "");
        closed_job.setStyle("CLOSED".equals(status) ? "-fx-background-color: #FEE2E2;" : "");
    }

    private void onManageJob(Job job) {
        Router.goTo(EMPLOYER_JOB_OVERVIEW, job);
    }

    private User currentEmployer() {
        if (!Router.context().isSignedIn()) {
            return null;
        }
        return Router.context().currentUser();
    }

    private int applicantsCount(Job job) {
        return job.getApplicationsCount() != null ? job.getApplicationsCount() : 0;
    }
}
