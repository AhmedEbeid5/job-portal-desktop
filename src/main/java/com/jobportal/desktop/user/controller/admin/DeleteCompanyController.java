package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.models.Company;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class DeleteCompanyController {

    @FXML
    private Label titleLabel;
    @FXML private Button cancelButton;
    @FXML private Button deleteButton;

    private boolean confirmed;

    @FXML
    private void initialize() {
        deleteButton.setOnAction(e -> {
            confirmed = true;
            close();
        });
        cancelButton.setOnAction(e -> close());
    }

    public void setCompany(Company company) {
        titleLabel.setText("Delete " + company.getName() + "?");
    }

    public boolean isConfirmed() { return confirmed; }

    private void close() {
        cancelButton.getScene().getWindow().hide();
    }
}