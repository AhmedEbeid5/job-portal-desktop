package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.JobApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ApplicationSentController {

    @FXML private Label applicationCount;
    @FXML private Button viewApplicationButton, doneButton;

    private JobApplication application;

    @FXML
    private void initialize() {
        viewApplicationButton.setOnAction(e -> {
            close();
            Router.goTo(Screens.APPLICATION_DETAILS, application);
        });
        // reload the job page so the new application count shows
        doneButton.setOnAction(e -> {
            close();
            Router.goTo(Screens.JOB_DETAILS, application.getJob());
        });
    }

    public void setApplication(JobApplication application) {
        this.application = application;
        applicationCount.setText(String.valueOf(application.getJob().getApplicationsCount()));
    }

    private void close() {
        doneButton.getScene().getWindow().hide();
    }
}