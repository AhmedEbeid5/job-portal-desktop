package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.models.Contact;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CloseMessageController {

    @FXML
    private Label titleLabel;
    @FXML private Button cancelButton;
    @FXML private Button closeButton;

    private boolean confirmed;

    @FXML
    private void initialize() {
        closeButton.setOnAction(e -> {
            confirmed = true;
            close();
        });
        cancelButton.setOnAction(e -> close());
    }

    public void setContact(Contact contact) {
        String subject = contact == null ? null : contact.getSubject();
        String title = (subject == null || subject.isBlank())
                ? "Close this message?"
                : "Close \"" + subject + "\"?";
        titleLabel.setText(title);
    }

    public boolean isConfirmed() { return confirmed; }

    private void close() {
        cancelButton.getScene().getWindow().hide();
    }
}
