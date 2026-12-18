package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.contact.repository.ContactRepository;
import com.jobportal.desktop.models.Contact;
import com.jobportal.desktop.models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.Instant;

import static com.jobportal.desktop.common.navigation.Screens.EMPLOYER_DASHBOARD;
import static com.jobportal.desktop.common.navigation.Screens.SEEKER_MESSAGE_SENT;

public class ContactAdmin {

    @FXML private Label emailLabel;
    @FXML private TextField subjectField;
    @FXML private TextArea messageArea;
    @FXML private Label formErrorLabel;

    private final ContactRepository contactRepository;

    public ContactAdmin(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @FXML
    private void initialize() {
        User user = currentUser();
        if (user != null) {
            String name = user.getName() != null ? user.getName() : "Employer";
            String email = user.getEmail() != null ? user.getEmail() : "";
            emailLabel.setText(name + " - " + email);
        }
    }

    @FXML
    public void cancel() {
        Router.goTo(EMPLOYER_DASHBOARD);
    }

    @FXML
    public void send() {
        String subject = subjectField.getText() != null ? subjectField.getText().trim() : "";
        String message = messageArea.getText() != null ? messageArea.getText().trim() : "";

        if (subject.isEmpty()) {
            showError("Subject is required.");
            subjectField.requestFocus();
            return;
        }
        if (message.isEmpty()) {
            showError("Message is required.");
            messageArea.requestFocus();
            return;
        }

        User user = currentUser();
        Contact contact = new Contact();
        contact.setName(user != null && user.getName() != null ? user.getName() : "Employer");
        contact.setEmail(user != null && user.getEmail() != null ? user.getEmail() : "");
        contact.setSubject(subject);
        contact.setMessage(message);
        contact.setUserType("EMPLOYER");
        contact.setStatus("PENDING");
        contact.setCreatedAt(Instant.now());
        contact.setCreatedBy(user != null && user.getName() != null ? user.getName() : "Employer");
        contactRepository.send(contact);

        showError("", false);
        subjectField.clear();
        messageArea.clear();
        DialogHelper.show(SEEKER_MESSAGE_SENT, null);
    }

    private User currentUser() {
        if (!Router.context().isSignedIn()) {
            return null;
        }
        return Router.context().currentUser();
    }

    private void showError(String message) {
        showError(message, true);
    }

    private void showError(String message, boolean error) {
        if (formErrorLabel == null) {
            return;
        }
        formErrorLabel.setText(message);
        formErrorLabel.setStyle(error ? "-fx-text-fill: #DC2626;" : "-fx-text-fill: #15803D;");
    }
}
