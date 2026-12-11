package com.jobportal.desktop.employer.controller;

import static com.jobportal.desktop.common.navigation.Screens.*;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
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
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class JobApplicants {

    public static class ApplicantItem {
        private final String candidateName;
        private final String email;
        private final String appliedAt;
        private String status;

        public ApplicantItem(String candidateName, String email, String appliedAt, String status) {
            this.candidateName = candidateName;
            this.email = email;
            this.appliedAt = appliedAt;
            this.status = status;
        }

        public String getCandidateName() {
            return candidateName;
        }

        public String getEmail() {
            return email;
        }

        public String getAppliedAt() {
            return appliedAt;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }

    private static final int PAGE_SIZE = 3;
    private static Job lastOpenedJob;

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
    private HBox headerHBox;

    @FXML
    private ListView<ApplicantItem> applicantsListView;

    @FXML
    private Label paginationInfoLabel;

    @FXML
    private Button previousButton;

    @FXML
    private Button nextButton;

    private final List<ApplicantItem> allApplicants = new ArrayList<>();
    private final ObservableList<ApplicantItem> displayedApplicants = FXCollections.observableArrayList();

    private Job currentJob;
    private int currentPage = 0;

    @FXML
    public void initialize() {
        applicantsListView.setItems(displayedApplicants);
        configureListCellFactory();

        Object data = Router.getData();
        if (data instanceof Job job) {
            this.currentJob = job;
            lastOpenedJob = job;
        } else if (lastOpenedJob != null) {
            this.currentJob = lastOpenedJob;
        }

        if (this.currentJob != null) {
            String title = firstNonBlank(invokeString(this.currentJob, "getTitle", "getJobTitle"), "Product designer");
            String company = firstNonBlank(invokeString(this.currentJob, "getCompanyName", "getCompany"), "Northstar");
            subtitleLabel.setText(title + " · " + company + " · Applications shown oldest first.");
            jobCompanyHeaderLabel.setText(title + " · " + company);
        }

        // Sample test data matching the view
        loadSampleApplicants();
        refreshPage();
    }

    private void loadSampleApplicants() {
        allApplicants.clear();
        allApplicants.add(new ApplicantItem("Sam Rivera", "sam.rivera@example.com", "Nov 1, 2026 · 09:14", "PENDING"));
        allApplicants.add(new ApplicantItem("Riley Chen", "riley.chen@example.com", "Nov 2, 2026 · 10:32", "IN_REVIEW"));
        allApplicants.add(new ApplicantItem("Alex Morgan", "alex.morgan@example.com", "Nov 3, 2026 · 14:05", "INTERVIEW"));
    }

    public void setApplicants(List<ApplicantItem> applicants) {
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
                candidateLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 14));
                candidateLabel.setTextFill(Color.web("#0F172A"));
                candidateLabel.setAlignment(Pos.CENTER_LEFT);

                emailLabel.setFont(Font.font("Calibri", 13.5));
                emailLabel.setTextFill(Color.web("#64748B"));
                emailLabel.setAlignment(Pos.CENTER_LEFT);

                appliedAtLabel.setFont(Font.font("Calibri", 13.5));
                appliedAtLabel.setTextFill(Color.web("#64748B"));
                appliedAtLabel.setAlignment(Pos.CENTER_LEFT);

                statusLabel.setFont(Font.font("Calibri", FontWeight.BOLD, 12.5));
                statusLabel.setTextFill(Color.web("#2563EB"));
                statusLabel.setAlignment(Pos.CENTER_LEFT);

                var btnCss = getClass().getResource("/styles/button-style2.css");
                if (btnCss != null) {
                    viewApplicationButton.getStylesheets().add(btnCss.toExternalForm());
                }
                viewApplicationButton.getStyleClass().add("btn-primary");
                viewApplicationButton.setFont(Font.font("Calibri", FontWeight.BOLD, 13));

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
                    ApplicantItem item = getItem();
                    if (item != null) {
                        onViewApplication(item);
                    }
                });

                setStyle("-fx-background-color: transparent; -fx-padding: 0 0 8 0;");
            }

            private GridPane createRowCard(ListView<ApplicantItem> lv) {
                GridPane grid = new GridPane();
                grid.setAlignment(Pos.CENTER_LEFT);
                grid.setMinHeight(64.0);
                grid.setPrefHeight(64.0);
                grid.prefWidthProperty().bind(lv.widthProperty().subtract(16.0));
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
            protected void updateItem(ApplicantItem item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    candidateLabel.setText(item.getCandidateName() != null ? item.getCandidateName() : "");
                    emailLabel.setText(item.getEmail() != null ? item.getEmail() : "");
                    appliedAtLabel.setText(item.getAppliedAt() != null ? item.getAppliedAt() : "");

                    String st = item.getStatus() != null ? item.getStatus().toUpperCase(Locale.ROOT) : "PENDING";
                    statusLabel.setText(st);
                    if ("REJECTED".equals(st)) {
                        statusLabel.setTextFill(Color.web("#DC2626"));
                    } else {
                        statusLabel.setTextFill(Color.web("#2563EB"));
                    }

                    setGraphic(rowCard);
                }
            }
        });
    }

    @FXML
    public void handleBackToJob(ActionEvent event) {
        if (currentJob != null) {
            Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, currentJob);
        } else {
            Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW);
        }
    }

    @FXML
    public void handlePreviousPage(ActionEvent event) {
        if (currentPage > 0) {
            currentPage--;
            refreshPage();
        }
    }

    @FXML
    public void handleNextPage(ActionEvent event) {
        int maxPage = Math.max(0, (allApplicants.size() - 1) / PAGE_SIZE);
        if (currentPage < maxPage) {
            currentPage++;
            refreshPage();
        }
    }

    private void onViewApplication(ApplicantItem item) {
        if (currentJob != null) {
            lastOpenedJob = currentJob;
        }
        Router.goTo(Screens.EMPLOYER_VIEW_APPLICANT, item);
    }

    private String invokeString(Object target, String... methodNames) {
        for (String name : methodNames) {
            try {
                Method m = target.getClass().getMethod(name);
                Object res = m.invoke(target);
                if (res != null) {
                    return res.toString();
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    private String firstNonBlank(String a, String b) {
        if (a != null && !a.isBlank()) return a;
        return b != null ? b : "";
    }
}