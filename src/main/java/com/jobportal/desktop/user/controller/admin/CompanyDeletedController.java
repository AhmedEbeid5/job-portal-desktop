package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.models.Company;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CompanyDeletedController {

    @FXML
    private Label messageLabel;
    @FXML private Button doneButton;

    @FXML
    private void initialize() {
        doneButton.setOnAction(e -> doneButton.getScene().getWindow().hide());
    }

    public void setCompany(Company company) {
        messageLabel.setText(company.getName() + " has been removed from the company directory. "
                + "All associated job listings and employer assignments were deleted.");
    }
}
