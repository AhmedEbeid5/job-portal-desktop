package com.jobportal.desktop.employer.controller;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static com.jobportal.desktop.common.navigation.Screens.*;

public class ViewApplicant {

    // Stores saved employer notes keyed by applicant email (or name fallback)
    private static final Map<String, String> SAVED_NOTES_BY_APPLICANT = new HashMap<>();

    @FXML
    private Label headerSubtitleLabel;

    @FXML
    private Label candidateNameLabel;

    @FXML
    private Label candidateMetaLabel;

    @FXML
    private Label candidateEmailLabel;

    @FXML
    private Label candidatePhoneLabel;

    @FXML
    private Label candidateProfileLabel;

    @FXML
    private Button portfolioButton;

    @FXML
    private Button resumeButton;

    @FXML
    private Label applicantStatusLabel;

    @FXML
    private Button changeApplicantStatusButton;

    @FXML
    private TextArea employerNotesArea;

    @FXML
    private Button saveNotesButton;

    @FXML
    private Button backToApplicantsButton;

    private JobApplicants.ApplicantItem currentApplicant;
    private String jobTitle = "Product designer";
    private String companyName = "Northstar";

    @FXML
    public void initialize() {
        Object data = Router.getData();
        if (data instanceof JobApplicants.ApplicantItem item) {
            setApplicant(item);
        } else {
            loadSavedNoteForCurrentApplicant();
            applyStatusStyle("PENDING");
        }
    }

    public void setApplicant(JobApplicants.ApplicantItem item) {
        this.currentApplicant = item;
        if (item == null) {
            return;
        }

        String name = nonBlank(item.getCandidateName(), "Sam Rivera");
        String email = nonBlank(item.getEmail(), "sam.rivera@example.com");
        String status = nonBlank(item.getStatus(), "PENDING").toUpperCase(Locale.ROOT);

        headerSubtitleLabel.setText(name + " · " + jobTitle + " · " + companyName);
        candidateNameLabel.setText(name);
        candidateEmailLabel.setText(email);
        applyStatusStyle(status);
        loadSavedNoteForCurrentApplicant();
    }

    private String getApplicantNoteKey() {
        if (currentApplicant != null) {
            if (currentApplicant.getEmail() != null && !currentApplicant.getEmail().isBlank()) {
                return currentApplicant.getEmail().trim().toLowerCase(Locale.ROOT);
            }
            if (currentApplicant.getCandidateName() != null && !currentApplicant.getCandidateName().isBlank()) {
                return currentApplicant.getCandidateName().trim().toLowerCase(Locale.ROOT);
            }
        }
        return candidateEmailLabel != null && !candidateEmailLabel.getText().isBlank()
                ? candidateEmailLabel.getText().trim().toLowerCase(Locale.ROOT)
                : "default_applicant";
    }

    private void loadSavedNoteForCurrentApplicant() {
        if (employerNotesArea == null) {
            return;
        }
        String savedNote = SAVED_NOTES_BY_APPLICANT.get(getApplicantNoteKey());
        if (savedNote != null) {
            // Keep it in the text area and editable
            employerNotesArea.setText(savedNote);
            employerNotesArea.positionCaret(savedNote.length());
        } else {
            employerNotesArea.clear();
        }
        employerNotesArea.setEditable(true);
    }

    private void applyStatusStyle(String status) {
        String normalized = (status == null || status.isBlank())
                ? "PENDING"
                : status.trim().toUpperCase(Locale.ROOT);

        if (currentApplicant != null) {
            currentApplicant.setStatus(normalized);
        }

        applicantStatusLabel.setText(normalized);
        if ("REJECTED".equals(normalized)) {
            applicantStatusLabel.setTextFill(Color.web("#DC2626"));
        } else {
            applicantStatusLabel.setTextFill(Color.web("#2563EB"));
        }
    }

    @FXML
    private void handleUpdateStatus(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(UPDATE_STATUS));
            Parent root = loader.load();

            UpdateApplicantStatus dialogController = loader.getController();
            String name = candidateNameLabel.getText();
            UpdateApplicantStatus.ApplicantStatus initialStatus =
                    UpdateApplicantStatus.parseStatus(applicantStatusLabel.getText());

            dialogController.setApplicantInfo(name, jobTitle, initialStatus);
            dialogController.setOnSave(newStatus -> applyStatusStyle(newStatus.name()));

            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            if (Router.getWindow() != null) {
                dialogStage.initOwner(Router.getWindow());
            }
            dialogStage.setScene(new Scene(root));
            dialogStage.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void handleSaveNotes(ActionEvent event) {
        if (employerNotesArea == null) {
            return;
        }
        String noteText = employerNotesArea.getText();
        String key = getApplicantNoteKey();
        SAVED_NOTES_BY_APPLICANT.put(key, noteText);

        // Ensure the saved text stays shown and editable in the text box
        employerNotesArea.setText(noteText);
        employerNotesArea.setEditable(true);
        employerNotesArea.positionCaret(noteText.length());

        showNotesSavedDialog(candidateNameLabel.getText());
    }

    private void showNotesSavedDialog(String applicantName) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/views/employer/notes-saved-dialog.fxml")
            );
            Parent root = loader.load();

            NotesSavedDialogController dialogController = loader.getController();
            dialogController.setApplicantName(applicantName);

            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            dialogStage.initStyle(StageStyle.TRANSPARENT);
            if (Router.getWindow() != null) {
                dialogStage.initOwner(Router.getWindow());
            }

            Scene scene = new Scene(root);
            scene.setFill(Color.TRANSPARENT);
            dialogStage.setScene(scene);
            dialogStage.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void handleBackToApplicants(ActionEvent event) {
        Router.goTo(Screens.EMPLOYER_JOB_APPLICANTS);
    }

    private String nonBlank(String value, String fallback) {
        return (value != null && !value.isBlank()) ? value : fallback;
    }
}