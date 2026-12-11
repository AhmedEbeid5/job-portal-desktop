package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class PromoteDialogController {

    @FXML private Label titleLabel, bodyLabel, changeLabel;
    private boolean confirmed;

    public void setUser(User user) {
        String firstName = user.getName().split(" ")[0];
        String from = user.getRole().getName();

        titleLabel.setText("Promote " + firstName + " to employer?");
        bodyLabel.setText("Change " + user.getEmail() + " from " + from + " to EMPLOYER. "
                + "This enables company assignment but does not assign a company automatically.");
        changeLabel.setText(from + " → EMPLOYER");
    }

    public boolean isConfirmed() { return confirmed; }

    @FXML private void onConfirm() {
        confirmed = true; close();
    }
    @FXML private void onCancel()  {
        close();
    }

    private void close() {
        titleLabel.getScene().getWindow().hide();
    }
}