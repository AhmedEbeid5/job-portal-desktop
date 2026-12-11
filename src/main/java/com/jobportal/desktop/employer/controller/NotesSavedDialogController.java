package com.jobportal.desktop.employer.controller;

import static com.jobportal.desktop.common.navigation.Screens.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class NotesSavedDialogController {

    @FXML
    private Label titleLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private Button doneButton;

    public void setApplicantName(String applicantName) {
        String name = (applicantName != null && !applicantName.isBlank()) ? applicantName : "Sam Rivera";
        messageLabel.setText(
                "Your hiring notes have been saved for " + name
                        + ". The application status and total application count are unchanged."
        );
    }

    @FXML
    private void handleDone(ActionEvent event) {
        Node source = (Node) event.getSource();
        if (source.getScene() != null && source.getScene().getWindow() instanceof Stage stage) {
            stage.close();
        }
    }
}