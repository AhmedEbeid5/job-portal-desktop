package com.jobportal.desktop.user.admin.controller;

import com.jobportal.desktop.common.components.ContactCell;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Contact;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class AdminContactsController {

    // ---------- List screen ----------
    @FXML private ListView<Contact> contactsList;

    // ---------- Details screen ----------
    @FXML private Label pageTitleLabel;
    @FXML private Label subtitleLabel;
    @FXML private Label subjectLabel;
    @FXML private Label statusChip;
    @FXML private Label fromLabel;
    @FXML private Label emailLabel;
    @FXML private Label typeLabel;
    @FXML private Label receivedLabel;
    @FXML private Label messageLabel;
    @FXML private Button closeMessageBtn;

    private static final DateTimeFormatter RECEIVED_FMT =
            DateTimeFormatter.ofPattern("MMM d, yyyy · HH:mm").withZone(ZoneId.systemDefault());

    private final ObservableList<Contact> contacts = FXCollections.observableArrayList();
    private Contact current;

    @FXML
    private void initialize() {
        if (contactsList != null) initList();      // list screen
        if (subjectLabel != null) initDetails();   // details screen
    }

    // ================= LIST =================
    private void initList() {
        contactsList.setItems(contacts);
        contactsList.setCellFactory(lv -> new ContactCell(this::openContact));
        contactsList.setPlaceholder(new Label("No pending messages"));
        contactsList.setSelectionModel(null);
        loadContacts();
    }

    private void loadContacts() {
        contacts.setAll(
                sample(1L, "Sarah Mitchell", "sarah.mitchell@northstar.example", "Question about my application",
                        "Hi, I'm reaching out about the Frontend Developer role at Northstar and would like to discuss the next steps.",
                        "SEEKER", 12),
                sample(2L, "James Carter", "james.carter@orbitlabs.example", "Partnership opportunity",
                        "Hello, we'd like to explore a collaboration for a backend service and would love to schedule a call.",
                        "EMPLOYER", 48),
                sample(3L, "Jordan Lee", "jordan.lee@example.com", "Question about my application",
                        "Hello Jobify team,\n\nI recently submitted an application for the Product Designer role at Northstar. "
                                + "Could you confirm whether my application was received and let me know how I can check its progress?\n\n"
                                + "Thank you for your help,\nJordan Lee",
                        "SEEKER", 150),
                sample(4L, "Amira Hassan", "amira.hassan@nilesystems.example", "Cannot update company profile",
                        "I'm trying to update our company logo but the page keeps showing an error after I upload the file.",
                        "EMPLOYER", 60 * 5)
        );

        // contacts.setAll(contactService.findPending());
    }

    private void openContact(Contact c) {
        Router.goTo(Screens.ADMIN_MESSAGES_INBOX, c);
    }

    // ================= DETAILS =================
    private void initDetails() {
        if (Router.getData() instanceof Contact c) {
            current = c;
            bind(c);
        }
    }

    private void bind(Contact c) {
        String status = c.getStatus() == null ? "—" : c.getStatus().toUpperCase();

        pageTitleLabel.setText("Message from " + orDash(c.getName()));
        subtitleLabel.setText(orDash(c.getUserType()) + " contact message · " + status);
        subjectLabel.setText(orDash(c.getSubject()));
        statusChip.setText(status);
        fromLabel.setText(orDash(c.getName()));
        emailLabel.setText(orDash(c.getEmail()));
        typeLabel.setText(orDash(c.getUserType()));
        receivedLabel.setText(c.getCreatedAt() == null ? "—" : RECEIVED_FMT.format(c.getCreatedAt()));
        messageLabel.setText(orDash(c.getMessage()));

        boolean pending = "PENDING".equalsIgnoreCase(c.getStatus());
        closeMessageBtn.setVisible(pending);
        closeMessageBtn.setManaged(pending);
    }

    @FXML
    private void onCloseMessage() {
        if (current == null) return;
        current.setStatus("CLOSED");
        // contactService.update(current);
        Router.goTo(Screens.ADMIN_MESSAGES);
    }

    @FXML
    private void onBack() {
        Router.goTo(Screens.ADMIN_MESSAGES);
    }

    // ================= helpers =================
    private static String orDash(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }

    // temporary
    private Contact sample(Long id, String name, String email, String subject, String message,
                           String userType, long minutesAgo) {
        Contact c = new Contact();
        c.setId(id);
        c.setName(name);
        c.setEmail(email);
        c.setSubject(subject);
        c.setMessage(message);
        c.setUserType(userType);
        c.setStatus("PENDING");
        c.setCreatedAt(Instant.now().minus(minutesAgo, ChronoUnit.MINUTES)); // BaseEntity setter, adjust if needed
        return c;
    }
}