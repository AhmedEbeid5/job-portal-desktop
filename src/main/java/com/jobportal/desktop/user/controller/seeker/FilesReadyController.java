package com.jobportal.desktop.user.seeker.controller;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class FilesReadyController {

    @FXML private Button doneBtn;

    @FXML
    private void initialize() {
        doneBtn.setOnAction(e -> {
            close();
            Router.goTo(Screens.SEEKER_PROFILE);
        });
    }

    private void close() {
        doneBtn.getScene().getWindow().hide();
    }
}
