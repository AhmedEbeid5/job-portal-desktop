package com.jobportal.desktop.user.seeker.controller;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class WithdrawApplicationController {

    @FXML private Button withdrawBtn;
    @FXML private Button keepBtn;

    @FXML
    private void initialize() {
        withdrawBtn.setOnAction(e -> {
            close();
            Platform.runLater(() -> DialogHelper.show(Screens.APPLICATION_WITHDRAWN, null));
        });
        keepBtn.setOnAction(e -> close());
    }

    private void close() {
        keepBtn.getScene().getWindow().hide();
    }
}
