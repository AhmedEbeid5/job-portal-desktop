package com.jobportal.desktop.employer.controller;

import static com.jobportal.desktop.common.navigation.Screens.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.Locale;
import java.util.function.Consumer;

public class UpdateApplicantStatus {

    public enum ApplicantStatus {
        PENDING,
        IN_REVIEW,
        INTERVIEW,
        HIRED,
        REJECTED
    }

    @FXML
    private Label applicantSubtitleLabel;

    @FXML
    private ToggleGroup statusToggleGroup;

    @FXML
    private ToggleButton pendingToggle;

    @FXML
    private ToggleButton inReviewToggle;

    @FXML
    private ToggleButton interviewToggle;

    @FXML
    private ToggleButton hiredToggle;

    @FXML
    private ToggleButton rejectedToggle;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;

    private ApplicantStatus selectedStatus = ApplicantStatus.PENDING;
    private Consumer<ApplicantStatus> onSaveCallback;

    @FXML
    public void initialize() {
        pendingToggle.setUserData(ApplicantStatus.PENDING);
        inReviewToggle.setUserData(ApplicantStatus.IN_REVIEW);
        interviewToggle.setUserData(ApplicantStatus.INTERVIEW);
        hiredToggle.setUserData(ApplicantStatus.HIRED);
        rejectedToggle.setUserData(ApplicantStatus.REJECTED);

        // Enforce single selection and highlight active option row
        statusToggleGroup.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == null && oldToggle != null) {
                // Prevent deselecting the active option so exactly 1 option stays selected
                statusToggleGroup.selectToggle(oldToggle);
                return;
            }
            updateRowStyles();
            if (newToggle != null && newToggle.getUserData() instanceof ApplicantStatus status) {
                selectedStatus = status;
            }
        });

        selectStatus(selectedStatus);
    }

    public void setApplicantInfo(String applicantName, String jobTitle, ApplicantStatus currentStatus) {
        String name = (applicantName != null && !applicantName.isBlank()) ? applicantName : "Applicant";
        String role = (jobTitle != null && !jobTitle.isBlank()) ? jobTitle : "Role";
        applicantSubtitleLabel.setText(name + " · " + role);
        if (currentStatus != null) {
            selectStatus(currentStatus);
        }
    }

    public void setOnSave(Consumer<ApplicantStatus> onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    public ApplicantStatus getSelectedStatus() {
        return selectedStatus;
    }

    public void selectStatus(ApplicantStatus status) {
        if (status == null) {
            return;
        }
        this.selectedStatus = status;
        for (Toggle toggle : statusToggleGroup.getToggles()) {
            if (toggle.getUserData() == status) {
                statusToggleGroup.selectToggle(toggle);
                break;
            }
        }
        updateRowStyles();
    }

    private void updateRowStyles() {
        Toggle selected = statusToggleGroup.getSelectedToggle();
        for (Toggle toggle : statusToggleGroup.getToggles()) {
            if (toggle instanceof ToggleButton btn) {
                boolean isSelected = toggle == selected;
                boolean isRejected = btn == rejectedToggle;
                if (isSelected) {
                    String borderColor = isRejected ? "#FCA5A5" : "#93C5FD";
                    String bgColor = isRejected ? "#FEF2F2" : "#EFF6FF";
                    btn.setStyle(
                            "-fx-background-color: " + bgColor + ";" +
                                    "-fx-border-color: " + borderColor + ";" +
                                    "-fx-border-width: 1.5;" +
                                    "-fx-border-radius: 6.0;" +
                                    "-fx-background-radius: 6.0;" +
                                    "-fx-alignment: CENTER_LEFT;" +
                                    "-fx-cursor: hand;"
                    );
                } else {
                    btn.setStyle(
                            "-fx-background-color: #F8FAFC;" +
                                    "-fx-border-color: #E2E8F0;" +
                                    "-fx-border-width: 1.0;" +
                                    "-fx-border-radius: 6.0;" +
                                    "-fx-background-radius: 6.0;" +
                                    "-fx-alignment: CENTER_LEFT;" +
                                    "-fx-cursor: hand;"
                    );
                }
            }
        }
    }

    @FXML
    private void handleSave(ActionEvent event) {
        Toggle selected = statusToggleGroup.getSelectedToggle();
        if (selected != null && selected.getUserData() instanceof ApplicantStatus status) {
            selectedStatus = status;
        }
        if (onSaveCallback != null) {
            onSaveCallback.accept(selectedStatus);
        }
        closeDialog(event);
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        closeDialog(event);
    }

    private void closeDialog(ActionEvent event) {
        Node source = (Node) event.getSource();
        if (source.getScene() != null && source.getScene().getWindow() instanceof Stage stage) {
            stage.close();
        }
    }

    public static ApplicantStatus parseStatus(String raw) {
        if (raw == null || raw.isBlank()) {
            return ApplicantStatus.PENDING;
        }
        try {
            return ApplicantStatus.valueOf(raw.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            return ApplicantStatus.PENDING;
        }
    }
}
