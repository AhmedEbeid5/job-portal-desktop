package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class LeaveWithoutSavingController {

    @FXML private Button discardBtn;
    @FXML private Button keepEditingBtn;

    @FXML
    private void initialize() {
        discardBtn.setOnAction(e -> {
            close();
            Router.goTo(Screens.SEEKER_PROFILE);
        });
        keepEditingBtn.setOnAction(e -> close());
    }

    private void close() {
        keepEditingBtn.getScene().getWindow().hide();
    }
}
