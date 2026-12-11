package com.jobportal.desktop.user.controller.admin;


import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class CompanyLogoController {

    @FXML
    private Button useSelectedLogoButton;
    @FXML private Button cancelButton;

    @FXML
    private void initialize() {
        useSelectedLogoButton.setOnAction(e -> close());
        cancelButton.setOnAction(e -> close());
    }

    private void close() {
        cancelButton.getScene().getWindow().hide();
    }
}
