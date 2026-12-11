package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class ApplicationWithdrawnController {

    @FXML private Button backToAppBtn;
    @FXML private Button doneBtn;

    @FXML
    private void initialize() {
        backToAppBtn.setOnAction(e -> goToApplications());
        doneBtn.setOnAction(e -> goToApplications());
    }

    private void goToApplications() {
        close();
        Router.goTo(Screens.MY_APPLICATIONS);
    }

    private void close() {
        doneBtn.getScene().getWindow().hide();
    }
}
