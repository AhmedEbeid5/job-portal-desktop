package com.jobportal.desktop.user.seeker.controller;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class UpdateFileFailedController {

    @FXML private Button chooseAnotherBtn;
    @FXML private Button cancelBtn;

    @FXML
    private void initialize() {
        chooseAnotherBtn.setOnAction(e -> {
            close();
            Platform.runLater(() -> DialogHelper.show(Screens.UPDATE_PROFILE_FILE, null));
        });
        cancelBtn.setOnAction(e -> close());
    }

    private void close() {
        cancelBtn.getScene().getWindow().hide();
    }
}
