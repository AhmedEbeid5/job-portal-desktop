package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.common.components.ContactCell;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Contact;
import com.jobportal.desktop.contact.repository.ContactRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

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

    private final ContactRepository contactRepository;

    public AdminContactsController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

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
        contacts.setAll(contactRepository.findPending()); //  only pending on screen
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

        boolean open = !"CLOSED".equalsIgnoreCase(c.getStatus());
        closeMessageBtn.setVisible(open);
        closeMessageBtn.setManaged(open);
    }

    @FXML
    private void onCloseMessage() {
        System.out.println("in 1");
        if (current == null) return;

        System.out.println("in 2");

        CloseMessageController confirm = DialogHelper.show(Screens.CLOSE_MESSAGE_DIALOG,
                (CloseMessageController c) -> c.setContact(current));
        if (!confirm.isConfirmed()) return;
        System.out.println("in 3");

        if (current.getId() != null) {
            System.out.println("in 3.5");
            contactRepository.close(Router.context().currentUser().getName(),current.getId());
        }

        System.out.println("in 4");

        current = null;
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
}