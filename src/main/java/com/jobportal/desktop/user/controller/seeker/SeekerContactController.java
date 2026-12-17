package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;


public class SeekerContactController {

    @FXML private TextField sebjectTextField;
    @FXML private TextField messageTextField;
    @FXML private Button sendMessageBtn;
    @FXML private Button cancelMessageBtn;

    @FXML
    private void initialize() {
        sendMessageBtn.setOnAction(e -> onSend());
        cancelMessageBtn.setOnAction(e -> onCancel());
    }

    private void onSend() {
        if (isBlank(sebjectTextField.getText())) {
            sebjectTextField.requestFocus();
            return;
        }
        if (isBlank(messageTextField.getText())) {
            messageTextField.requestFocus();
            return;
        }

        DialogHelper.show(Screens.SEEKER_MESSAGE_SENT, null);
        sebjectTextField.clear();
        messageTextField.clear();
    }

    private void onCancel() {
        sebjectTextField.clear();
        messageTextField.clear();
        Router.goTo(Screens.SEEKER_PROFILE);
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
