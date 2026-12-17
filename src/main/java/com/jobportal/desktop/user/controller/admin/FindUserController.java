package com.jobportal.desktop.user.controller.admin;

import com.jobportal.desktop.common.components.UserCard;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.AdminRepository;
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

import java.util.List;
import java.util.Optional;

public class FindUserController {

    private final AdminRepository adminRepository;

    public FindUserController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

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

    @FXML
    private void initialize() {
        UserCard.applyColumns(headerGrid);

        userList.setItems(users);
        userList.setCellFactory(lv -> new UserCard(this::onViewUser));
        userList.setPlaceholder(new Label("No users found."));

        loadUsers("");
    }

    // ---------- search ----------

    @FXML
    private void onSearch() {
        loadUsers(searchField.getText());
        showDirectory();
    }

    private void loadUsers(String email) {
        users.setAll(adminRepository.findUsers(email));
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
        if (selectedUser == null || selectedUser.getId() == null) return;
        PromoteDialogController dialog = DialogHelper.show(Screens.PROMOTE_DIALOG,
                (PromoteDialogController c) -> c.setUser(selectedUser));

        if (dialog.isConfirmed()) {
            Optional<User> updated = adminRepository.promoteToEmployer(selectedUser.getId());
            if (updated.isPresent()) {
                User user = updated.get();
                selectedUser = user;
                loadUsers(searchField.getText());
                onViewUser(user);
            }
        }
    }

    @FXML
    private void onAssign() {
        if (selectedUser == null || selectedUser.getId() == null) return;
        List<Company> companies = adminRepository.getCompaniesForAssignment();
        AssignDialogController dialog = DialogHelper.show(Screens.ASSIGN_DIALOG,
                (AssignDialogController c) -> {
                    c.setUser(selectedUser);
                    c.setCompanies(companies);
                });

        Company chosen = dialog.getSelected();
        if (chosen != null) {
            Optional<User> updated = adminRepository.assignCompany(selectedUser.getId(), chosen);
            if (updated.isPresent()) {
                User user = updated.get();
                selectedUser = user;
                loadUsers(searchField.getText());
                onViewUser(user);
            }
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
}