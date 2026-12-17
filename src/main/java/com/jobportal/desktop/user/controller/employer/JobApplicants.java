package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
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
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class JobApplicants {

    private static final int PAGE_SIZE = 3;

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("MMM d, yyyy · HH:mm", Locale.ENGLISH)
                    .withZone(ZoneId.systemDefault());

    @FXML
    private Label subtitleLabel;

    @FXML
    private Label jobCompanyHeaderLabel;

    @FXML
    private Button backToJobButton;

    @FXML
    private Label totalApplicantsLabel;

    @FXML
    private Label sortOrderLabel;

    @FXML
    private ListView<JobApplication> applicantsListView;

    @FXML
    private Label paginationInfoLabel;

    @FXML
    private Button previousButton;

    @FXML
    private Button nextButton;

    private final EmployerRepository repository;

    private final List<JobApplication> allApplicants = new ArrayList<>();
    private final ObservableList<JobApplication> displayedApplicants = FXCollections.observableArrayList();

    private Job currentJob;
    private int currentPage = 0;

    public JobApplicants(EmployerRepository repository) {
        this.repository = repository;
    }

    @FXML
    public void initialize() {
        applicantsListView.setItems(displayedApplicants);
        configureListCellFactory();

        Object data = Router.getData();
        if (data instanceof Job job) {
            currentJob = job;
        }

        String title = currentJob != null && currentJob.getTitle() != null && !currentJob.getTitle().isBlank()
                ? currentJob.getTitle()
                : "Job";
        String company = currentJob != null ? companyName(currentJob) : "your company";
        subtitleLabel.setText(title + " · " + company + " · Applications shown oldest first.");
        jobCompanyHeaderLabel.setText(title + " · " + company);
        sortOrderLabel.setText("Sorted by application time · Oldest first");

        loadApplicants();
    }

    private void loadApplicants() {
        allApplicants.clear();
        if (currentJob != null) {
            allApplicants.addAll(repository.getApplicants(currentEmployer(), currentJob));
        }
        currentPage = 0;
        refreshPage();
    }

    public void setApplicants(List<JobApplication> applicants) {
        allApplicants.clear();
        if (applicants != null) {
            allApplicants.addAll(applicants);
        }
        currentPage = 0;
        refreshPage();
    }

    private void refreshPage() {
        int total = allApplicants.size();
        totalApplicantsLabel.setText(String.valueOf(total));

        if (total == 0) {
            displayedApplicants.clear();
            paginationInfoLabel.setText("Showing 0 of 0");
            previousButton.setDisable(true);
            nextButton.setDisable(true);
            return;
        }

        int maxPage = Math.max(0, (total - 1) / PAGE_SIZE);
        if (currentPage > maxPage) {
            currentPage = maxPage;
        }

        int fromIndex = currentPage * PAGE_SIZE;
        int toIndex = Math.min(fromIndex + PAGE_SIZE, total);

        displayedApplicants.setAll(allApplicants.subList(fromIndex, toIndex));
        paginationInfoLabel.setText("Showing " + (fromIndex + 1) + "–" + toIndex + " of " + total);

        previousButton.setDisable(currentPage == 0);
        nextButton.setDisable(toIndex >= total);
    }

    private void configureListCellFactory() {
        applicantsListView.setCellFactory(lv -> new ListCell<>() {
            private final GridPane rowCard = createRowCard(lv);
            private final Label candidateLabel = new Label();
            private final Label emailLabel = new Label();
            private final Label appliedAtLabel = new Label();
            private final Label statusLabel = new Label();
            private final Button viewApplicationButton = new Button("View application");

            {
                candidateLabel.setFont(Font.font("Inter 24pt SemiBold", 14));
                candidateLabel.setTextFill(Color.web("#0F172A"));
                candidateLabel.setAlignment(Pos.CENTER_LEFT);

                emailLabel.setFont(Font.font("Inter 24pt", 13.5));
                emailLabel.setTextFill(Color.web("#64748B"));
                emailLabel.setAlignment(Pos.CENTER_LEFT);

                appliedAtLabel.setFont(Font.font("Inter 24pt", 13.5));
                appliedAtLabel.setTextFill(Color.web("#64748B"));
                appliedAtLabel.setAlignment(Pos.CENTER_LEFT);

                statusLabel.setFont(Font.font("Inter 24pt SemiBold", 12.5));
                statusLabel.setTextFill(Color.web("#2563EB"));
                statusLabel.setAlignment(Pos.CENTER_LEFT);
                viewApplicationButton.getStyleClass().add("btn-outline");
                viewApplicationButton.setFont(Font.font("Inter 24pt SemiBold", 13));

                GridPane.setHalignment(candidateLabel, HPos.LEFT);
                GridPane.setHalignment(emailLabel, HPos.LEFT);
                GridPane.setHalignment(appliedAtLabel, HPos.LEFT);
                GridPane.setHalignment(statusLabel, HPos.LEFT);
                GridPane.setHalignment(viewApplicationButton, HPos.RIGHT);

                rowCard.add(candidateLabel, 0, 0);
                rowCard.add(emailLabel, 1, 0);
                rowCard.add(appliedAtLabel, 2, 0);
                rowCard.add(statusLabel, 3, 0);
                rowCard.add(viewApplicationButton, 4, 0);

                viewApplicationButton.setOnAction(e -> {
                    JobApplication item = getItem();
                    if (item != null) {
                        onViewApplication(item);
                    }
                });

                setStyle("-fx-background-color: transparent; -fx-padding: 0 0 8 0;");
            }

            private GridPane createRowCard(ListView<JobApplication> listView) {
                GridPane grid = new GridPane();
                grid.setAlignment(Pos.CENTER_LEFT);
                grid.setMinHeight(64.0);
                grid.setPrefHeight(64.0);
                grid.prefWidthProperty().bind(listView.widthProperty().subtract(16.0));
                grid.setPadding(new Insets(10, 24, 10, 24));
                grid.setStyle(
                        "-fx-background-color: #FFFFFF;" +
                                "-fx-border-color: #E2E8F0;" +
                                "-fx-border-width: 1;" +
                                "-fx-border-radius: 6;" +
                                "-fx-background-radius: 6;"
                );

                ColumnConstraints col0 = new ColumnConstraints();
                col0.setPercentWidth(22.0);
                col0.setHalignment(HPos.LEFT);

                ColumnConstraints col1 = new ColumnConstraints();
                col1.setPercentWidth(28.0);
                col1.setHalignment(HPos.LEFT);

                ColumnConstraints col2 = new ColumnConstraints();
                col2.setPercentWidth(20.0);
                col2.setHalignment(HPos.LEFT);

                ColumnConstraints col3 = new ColumnConstraints();
                col3.setPercentWidth(15.0);
                col3.setHalignment(HPos.LEFT);

                ColumnConstraints col4 = new ColumnConstraints();
                col4.setPercentWidth(15.0);
                col4.setHalignment(HPos.RIGHT);

                grid.getColumnConstraints().addAll(col0, col1, col2, col3, col4);
                return grid;
            }

            @Override
            protected void updateItem(JobApplication item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                    return;
                }

                User applicant = item.getUser();
                String candidateName = applicant != null && applicant.getName() != null && !applicant.getName().isBlank()
                        ? applicant.getName()
                        : "Applicant";
                candidateLabel.setText(candidateName);
                emailLabel.setText(applicant != null && applicant.getEmail() != null ? applicant.getEmail() : "");
                appliedAtLabel.setText(formatAppliedAt(item.getAppliedAt()));

                String status = item.getStatus() != null ? item.getStatus().toUpperCase(Locale.ROOT) : "";
                statusLabel.setText(status.isEmpty() ? "PENDING" : status);
                statusLabel.setTextFill("REJECTED".equals(status)
                        ? Color.web("#DC2626")
                        : Color.web("#2563EB"));

                setGraphic(rowCard);
            }
        });
    }

    @FXML
    public void handleBackToJob() {
        if (currentJob != null) {
            Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, currentJob);
        } else {
            Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW);
        }
    }

    @FXML
    public void handlePreviousPage() {
        if (currentPage > 0) {
            currentPage--;
            refreshPage();
        }
    }

    @FXML
    public void handleNextPage() {
        int maxPage = Math.max(0, (allApplicants.size() - 1) / PAGE_SIZE);
        if (currentPage < maxPage) {
            currentPage++;
            refreshPage();
        }
    }

    private void onViewApplication(JobApplication item) {
        Router.goTo(Screens.EMPLOYER_VIEW_APPLICANT, item);
    }

    private String formatAppliedAt(Instant appliedAt) {
        return appliedAt != null ? DATE_TIME_FORMATTER.format(appliedAt) : "";
    }

    private String companyName(Job job) {
        if (job.getCompany() != null && job.getCompany().getName() != null && !job.getCompany().getName().isBlank()) {
            return job.getCompany().getName();
        }
        return "your company";
    }

    private User currentEmployer() {
        if (!Router.context().isSignedIn()) {
            return null;
        }
        return Router.context().currentUser();
    }
}
