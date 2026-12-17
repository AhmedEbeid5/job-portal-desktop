package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.JobApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AlreadyAppliedController {

    @FXML private Button viewApplicationButton, keepBrowsingButton;

    private JobApplication application;

    @FXML
    private void initialize() {
        viewApplicationButton.setOnAction(e -> {
            close();
            Router.goTo(Screens.APPLICATION_DETAILS, application);
        });
        keepBrowsingButton.setOnAction(e -> {
            close();
            Router.goTo(Screens.FIND_JOBS);
        });
    }

    public void setApplication(JobApplication application) {
        this.application = application;
    }

    private void close() {
        keepBrowsingButton.getScene().getWindow().hide();
    }
}