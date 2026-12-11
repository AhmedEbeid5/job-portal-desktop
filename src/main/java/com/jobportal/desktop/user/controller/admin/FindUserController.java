package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.common.components.UserCard;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Role;
import com.jobportal.desktop.models.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class FindUserController {

    @FXML private Label pageTitle, pageSubtitle, searchHeading, searchHint;
    @FXML private TextField searchField;
    @FXML private HBox chipsBox;

    @FXML private VBox directoryCard;
    @FXML private GridPane headerGrid;
    @FXML private ListView<User> userList;

    @FXML private VBox detailCard, employerBanner;
    @FXML private Label detailName, detailEmail, roleBadge, companyValue, eligibilityValue, accessText;
    @FXML private Button promoteButton, assignButton, lockedButton;

    private User selectedUser;

    private final ObservableList<User> users = FXCollections.observableArrayList();

    private final List<User> allUsers = List.of(
            user(1L, "Jordan Lee", "jordan.lee@example.com", "JOB_SEEKER"),
            user(2L, "Avery Morgan", "avery.morgan@example.com", "ADMIN"),
            user(3L, "Sam Carter", "sam.carter@example.com", "EMPLOYER")
    );

    @FXML
    private void initialize() {
        UserCard.applyColumns(headerGrid);

        userList.setItems(users);
        userList.setCellFactory(lv -> new UserCard(this::onViewUser));
        userList.setPlaceholder(new Label("No users found."));

        users.setAll(fetchUsers(""));
    }

    // ---------- search ----------

    @FXML
    private void onSearch() {
        users.setAll(fetchUsers(searchField.getText()));
        showDirectory();
    }

    // TODO: replace the body with your service call
    private List<User> fetchUsers(String email) {
        String q = email == null ? "" : email.trim().toLowerCase();

        List<User> result = new ArrayList<>();
        for (User u : allUsers) {
            if (u.getEmail().toLowerCase().contains(q)) {
                result.add(u);
            }
        }
        return result;
    }

    // ---------- switching between the two views ----------

    private void showDirectory() {
        pageTitle.setText("Find a user");
        pageSubtitle.setText("Search by email to manage a user's role and company assignment.");
        setShown(searchHeading, true);
        setShown(searchHint, true);
        setShown(directoryCard, true);
        setShown(detailCard, false);
    }

    private void onViewUser(User user) {
        selectedUser = user;
        String role = roleName(user);
        String firstName = user.getName().split(" ")[0];

        pageTitle.setText(user.getName());
        setShown(searchHeading, false);
        setShown(searchHint, false);
        setShown(directoryCard, false);
        setShown(detailCard, true);

        detailName.setText(user.getName());
        detailEmail.setText(user.getEmail());
        roleBadge.setText(role);
        companyValue.setText(user.getCompany() == null ? "Not assigned" : user.getCompany().getName());

        if (role.equals("EMPLOYER")) {
            pageSubtitle.setText(user.getEmail() + " · Employer management");
            eligibilityValue.setText("Eligible for company assignment");
            accessText.setText(firstName + " is an existing employer and can be assigned to a company. "
                    + "Company assignment does not change their role.");
            configure(false, true, true, false);
        } else if (role.equals("ADMIN")) {
            pageSubtitle.setText(user.getEmail() + " · Administrator");
            eligibilityValue.setText("Protected administrator");
            accessText.setText("Administrators cannot be promoted, demoted or assigned to a company. "
                    + "This protected account has no eligible role actions.");
            configure(false, false, false, true);
        } else {   // JOB_SEEKER
            pageSubtitle.setText(user.getEmail() + " · User management");
            eligibilityValue.setText("Eligible for employer promotion");
            accessText.setText("Company assignment is only available to existing employers. Promote "
                    + firstName + " to EMPLOYER first; assignment never changes a user's role.");
            configure(true, true, false, false);
        }
    }

    /** promote / assign visible, assign enabled, locked visible */
    private void configure(boolean promote, boolean assign, boolean assignEnabled, boolean locked) {
        setShown(employerBanner, assignEnabled);
        setShown(promoteButton, promote);
        setShown(assignButton, assign);
        setShown(lockedButton, locked);

        assignButton.setDisable(!assignEnabled);
        assignButton.getStyleClass().removeAll("btn-primary", "btn-muted");
        assignButton.getStyleClass().add(assignEnabled ? "btn-primary" : "btn-muted");
    }

    // ---------- buttons ----------

    @FXML
    private void onPromote() {
        PromoteDialogController dialog = DialogHelper.show(Screens.PROMOTE_DIALOG,
                (PromoteDialogController c) -> c.setUser(selectedUser));

        if (dialog.isConfirmed()) {
            // TODO: call your service to promote the user
            Role role = new Role();
            role.setName("EMPLOYER");
            selectedUser.setRole(role);
            userList.refresh();
            onViewUser(selectedUser);
        }
    }

    @FXML
    private void onAssign() {
        //temp
        List<Company> companies = List.of(
                company("Northstar"), company("Orbit Labs"));
        AssignDialogController dialog = DialogHelper.show(Screens.ASSIGN_DIALOG,
                (AssignDialogController c) -> {
                    c.setUser(selectedUser);
                    c.setCompanies(companies);
                });

        Company chosen = dialog.getSelected();
        if (chosen != null) {
            // TODO: call your service to assign the company
            selectedUser.setCompany(chosen);
            onViewUser(selectedUser);
        }
    }

    @FXML
    private void onBack() {
        showDirectory();
    }

    // ---------- helpers ----------

    private void setShown(Node node, boolean shown) {
        node.setVisible(shown);
        node.setManaged(shown);
    }

    private String roleName(User user) {
        return user.getRole() == null ? "" : user.getRole().getName();
    }

    // temporary
    private User user(Long id, String name, String email, String roleName) {
        User u = new User();
        u.setId(id);
        u.setName(name);
        u.setEmail(email);
        Role role = new Role();
        role.setName(roleName);
        u.setRole(role);
        return u;
    }
    // temporary
    private Company company(String name) {
        Company c = new Company();
        c.setName(name);
        return c;
    }
}