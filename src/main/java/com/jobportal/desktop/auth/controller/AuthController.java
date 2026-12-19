package com.jobportal.desktop.auth.controller;

import com.jobportal.desktop.auth.repository.AuthRepository;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.common.validation.FormValidator;
import com.jobportal.desktop.config.AppContext;
import com.jobportal.desktop.models.User;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;
import java.util.Optional;

public class AuthController {
    private final AppContext appContext;
    private final AuthRepository authRepository;

    public AuthController(AuthRepository authRepository) {
        this.authRepository = authRepository;
        this.appContext = Router.context();
    }

    @FXML private TextField nameField, emailField, phoneField, visiblePasswordField;
    @FXML private PasswordField passwordField;
    @FXML private ImageView eyeIcon;
    @FXML private Label errorLabel;

    @FXML private TextField loginEmailField, loginVisiblePasswordField;
    @FXML private PasswordField loginPasswordField;
    @FXML private Button signInButton;
    @FXML private ImageView loginEyeIcon;
    @FXML private Label loginErrorLabel;

    @FXML private Label stepLabel;
    @FXML private TextField jobTitleField, locationField;
    @FXML private ComboBox<String> experienceBox;
    @FXML private TextArea bioArea;
    @FXML private Label profileErrorLabel;

    private static boolean seekerSelected;
    private static String pendingName;
    private static String pendingEmail;
    private static String pendingPhone;
    private static String pendingPassword;
    private final Image eye = loadIcon("/icons/eye_icon.png");
    private final Image eyeOff = loadIcon("/icons/eye_off_icon.png");

    @FXML
    private void initialize() {
        if (experienceBox != null) {
            experienceBox.getItems().setAll("Student / Intern", "Junior (0-2 years)",
                    "Mid-level (2-5 years)", "Senior (5+ years)", "Lead / Manager");
        }
        if (loginPasswordField != null) {
            loginVisiblePasswordField.textProperty().bindBidirectional(loginPasswordField.textProperty());
            signInButton.setDefaultButton(true);
            clearError(loginErrorLabel);
        }
        if (passwordField != null) {
            visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());
            clearError(errorLabel);
            if (!seekerSelected && stepLabel != null) {
                stepLabel.setText("Employer Account");
            }
        }
        clearError(profileErrorLabel);
    }

    @FXML
    private void onBackToDetails() {
        Router.goTo(Screens.SEEKER_SIGN_UP);
    }

    @FXML
    private void onSaveProfile() {
        String error = FormValidator.validateProfile(text(jobTitleField), text(locationField),
                bioArea == null ? "" : bioArea.getText());
        if (error != null) {
            showError(profileErrorLabel, error);
            return;
        }
        completeSeekerSignUp();
    }

    @FXML
    private void onSkipProfile() {
        completeSeekerSignUp();
    }

    @FXML
    private void onTogglePassword() {
        togglePassword(passwordField, visiblePasswordField, eyeIcon);
    }

    @FXML
    private void loginOnTogglePassword() {
        togglePassword(loginPasswordField, loginVisiblePasswordField, loginEyeIcon);
    }

    private void togglePassword(TextField hidden, TextField visible, ImageView icon) {
        boolean show = !visible.isVisible();
        visible.setVisible(show);
        hidden.setVisible(!show);
        if (icon != null) icon.setImage(show ? eyeOff : eye);
    }

    @FXML
    private void onBack() {
        Router.goTo(Screens.CHOOSE_ACCOUNT);
    }

    @FXML
    private void onContinue() {
        String name = text(nameField);
        String email = text(emailField);
        String phone = text(phoneField);
        String password = passwordField == null ? "" : passwordField.getText();
        String error = FormValidator.validateSignUp(name, email, phone, password);
        if (error != null) {
            showError(errorLabel, error);
            return;
        }
        if (authRepository.emailExists(email)) {
            showError(errorLabel, "An account with this email already exists.");
            return;
        }
        clearError(errorLabel);
        if (seekerSelected) {
            pendingName = name;
            pendingEmail = email;
            pendingPhone = phone;
            pendingPassword = password;
            Router.goTo(Screens.SEEKER_SIGN_UP_STEP2);
        } else {
            User newUser = new User(name, email, phone);
            Optional<User> response = authRepository.signUpEmployer(newUser, password);
            if(response.isPresent()) {
                appContext.setUser(response.get());
                System.out.println("New employer account created: " + response.get().getEmail());
                Router.goTo(Screens.EMPLOYER_ACCESS);   // a new employer has no company assigned yet
            }else{
                showError(errorLabel, "Could not create employer account. Please try again.");
            }
        }
    }

    @FXML
    private void onSignIn() {
        String email = text(loginEmailField);
        String password = loginPasswordField == null ? "" : loginPasswordField.getText();
        String error = FormValidator.validateLogin(email, password);
        if (error != null) {
            showError(loginErrorLabel, error);
            return;
        }
        User probe = new User();
        probe.setEmail(email);
        Optional<User> user = authRepository.login(probe, password);
        if (user.isEmpty()) {
            showError(loginErrorLabel, "Invalid email or password.");
            return;
        }
        clearError(loginErrorLabel);
        User loggedInUser = user.get();
        System.out.println(loggedInUser.isAdmin());
        appContext.setUser(loggedInUser);
        if(loggedInUser.isAdmin()){
            Router.goTo(Screens.ADMIN_COMPANIES);
        }else if(loggedInUser.isEmployer()){
            Router.goTo(Screens.EMPLOYER_DASHBOARD);
        }else{
            Router.goTo(Screens.SEEKER_HOME);
        }

    }

    @FXML
    private void onJobSeeker() {
        seekerSelected = true;
        Router.goTo(Screens.SEEKER_SIGN_UP);
    }

    @FXML
    private void onEmployer() {
        seekerSelected = false;
        Router.goTo(Screens.SEEKER_SIGN_UP);
    }

    private void completeSeekerSignUp() {
        if (pendingName == null || pendingEmail == null || pendingPassword == null) {
            showError(profileErrorLabel, "Please complete your account details first.");
            Router.goTo(Screens.SEEKER_SIGN_UP);
            return;
        }
        if (authRepository.emailExists(pendingEmail)) {
            showError(profileErrorLabel, "An account with this email already exists.");
            Router.goTo(Screens.SEEKER_SIGN_UP);
            return;
        }
        User newUser = new User(pendingName, pendingEmail, pendingPhone);
        Optional<User> saved = authRepository.signUp(
                newUser,
                pendingPassword,
                text(jobTitleField),
                text(locationField),
                experienceBox == null ? null : experienceBox.getValue(),
                bioArea == null ? "" : bioArea.getText().trim());
        if (saved.isEmpty()) {
            showError(profileErrorLabel, "Could not create account. Please try again.");
            return;
        }
        User user = saved.get();
        if (user.getProfile() == null) {
            showError(profileErrorLabel, "Account created but profile could not be saved.");
            return;
        }
        appContext.setUser(user);
        System.out.println("New seeker account created: " + user.getEmail() + ", profileId=" + user.getProfile().getId());
        clearPendingSignUp();
        Router.goTo(Screens.SEEKER_HOME);
    }

    private static void clearPendingSignUp() {
        pendingName = null;
        pendingEmail = null;
        pendingPhone = null;
        pendingPassword = null;
    }

    private static String text(TextField field) {
        return field == null || field.getText() == null ? "" : field.getText().trim();
    }

    private static void showError(Label label, String message) {
        if (label == null) return;
        label.setText(message);
        label.setVisible(true);
    }

    private static void clearError(Label label) {
        if (label == null) return;
        label.setText("");
        label.setVisible(false);
    }

    private Image loadIcon(String path) {
        return new Image(Objects.requireNonNull(
                getClass().getResource(path), "Icon not found: " + path).toExternalForm());
    }
}
