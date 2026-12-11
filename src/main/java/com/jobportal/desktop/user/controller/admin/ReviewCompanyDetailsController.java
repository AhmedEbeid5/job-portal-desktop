package com.jobportal.desktop.user.controller.admin;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ReviewCompanyDetailsController {

    @FXML
    private Button backToFormButton;

    @FXML
    private void initialize() {
        backToFormButton.setOnAction(e -> backToFormButton.getScene().getWindow().hide());
    }
}