package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.contact.repository.ContactRepository;
import com.jobportal.desktop.models.Contact;
import com.jobportal.desktop.models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.Instant;

public class SeekerContactController {

    @FXML private Label emailLabel;
    @FXML private TextField sebjectTextField;
    @FXML private TextField messageTextField;
    @FXML private Button sendMessageBtn;
    @FXML private Button cancelMessageBtn;

    private final ContactRepository contactRepository;

    public SeekerContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @FXML
    private void initialize() {
        User user = currentUser();
        if (user != null) {
            String name = user.getName() != null ? user.getName() : "Seeker";
            String email = user.getEmail() != null ? user.getEmail() : "";
            emailLabel.setText(name + " - " + email);
        }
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

        User user = currentUser();
        Contact contact = new Contact();
        contact.setName(user != null && user.getName() != null ? user.getName() : "Seeker");
        contact.setEmail(user != null && user.getEmail() != null ? user.getEmail() : "");
        contact.setSubject(sebjectTextField.getText().trim());
        contact.setMessage(messageTextField.getText().trim());
        contact.setUserType("JOB_SEEKER");
        contact.setStatus("PENDING");
        contact.setCreatedAt(Instant.now());
        contact.setCreatedBy(user != null && user.getName() != null ? user.getName() : "Seeker");
        contactRepository.send(contact);

        DialogHelper.show(Screens.SEEKER_MESSAGE_SENT, null);
        sebjectTextField.clear();
        messageTextField.clear();
    }

    private void onCancel() {
        sebjectTextField.clear();
        messageTextField.clear();
        Router.goTo(Screens.SEEKER_PROFILE);
    }

    private User currentUser() {
        if (!Router.context().isSignedIn()) {
            return null;
        }
        return Router.context().currentUser();
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
