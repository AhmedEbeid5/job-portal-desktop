package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class ProfileUpdatedController {

    @FXML private Button viewProfileBtn;
    @FXML private Button doneBtn;

    @FXML
    private void initialize() {
        viewProfileBtn.setOnAction(e -> {
            close();
            Router.goTo(Screens.SEEKER_PROFILE);
        });
        doneBtn.setOnAction(e -> {
            close();
            Router.goTo(Screens.MY_APPLICATIONS);
        });
    }

    private void close() {
        doneBtn.getScene().getWindow().hide();
    }
}
