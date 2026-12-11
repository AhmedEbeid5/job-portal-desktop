package com.jobportal.desktop.auth.controller;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;

public class AuthController {

    @FXML
    private TextField nameField, emailField, phoneField, visiblePasswordField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private ImageView eyeIcon;


    @FXML
    private TextField loginEmailField, loginVisiblePasswordField;
    @FXML
    private PasswordField loginPasswordField;
    @FXML
    private CheckBox rememberCheck;
    @FXML
    private Button signInButton;
    @FXML
    private ImageView loginEyeIcon;
    @FXML
    private Label stepLabel;
    private static boolean seekerSelected;
    private final Image eye = loadIcon("/icons/eye_icon.png");
    private final Image eyeOff = loadIcon("/icons/eye_off_icon.png");

    @FXML
    private TextField jobTitleField, locationField;
    @FXML
    private ComboBox<String> experienceBox;
    @FXML
    private TextArea bioArea;

    @FXML
    private void initialize() {
        if (experienceBox != null) {
            experienceBox.getItems().setAll("Student / Intern", "Junior (0-2 years)",
                    "Mid-level (2-5 years)", "Senior (5+ years)", "Lead / Manager");
        }
        if (loginPasswordField != null) {
            loginVisiblePasswordField.textProperty().bindBidirectional(loginPasswordField.textProperty());
            signInButton.setDefaultButton(true);
        }
        if (passwordField == null) return;   // not the register screen
        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());
        if (!seekerSelected) {
            stepLabel.setText("Employer Account");
        }


    }

    @FXML
    private void onBackToDetails() {
        Router.goTo(Screens.SEEKER_SIGN_UP);
    }

    @FXML
    private void onSaveProfile() {
        System.out.println(jobTitleField.getText() + " / " + locationField.getText()
                + " / " + experienceBox.getValue() + " / " + bioArea.getText());
    }

    @FXML
    private void onSkipProfile() {
        System.out.println("Skip profile");
    }

    @FXML
    private void onTogglePassword() {
        togglePassword(passwordField, visiblePasswordField, eyeIcon);
    }

    @FXML
    private void loginOnTogglePassword() {
        togglePassword(loginPasswordField, loginVisiblePasswordField, loginEyeIcon);
    }

    private void togglePassword(TextField passwordField, TextField visiblePasswordField, ImageView eyeIcon) {
        boolean show = !visiblePasswordField.isVisible();
        visiblePasswordField.setVisible(show);
        passwordField.setVisible(!show);
        eyeIcon.setImage(show ? eyeOff : eye);
    }


    @FXML
    private void onBack() {
        Router.goTo(Screens.CHOOSE_ACCOUNT);
    }

    @FXML
    private void onContinue() {
        if (seekerSelected) {
            Router.goTo(Screens.SEEKER_SIGN_UP_STEP2);
        } else {
            Router.goTo(Screens.EMPLOYER_ACCESS);   // a new employer has no company assigned yet
        }
        /*
        if (nameField.getText().isBlank() || emailField.getText().isBlank()
                || phoneField.getText().isBlank()) {
            errorLabel.setText("Please fill in all fields.");
        } else if (!emailField.getText().contains("@")) {
            errorLabel.setText("Enter a valid email.");
        } else if (passwordField.getText().length() < 8) {
            errorLabel.setText("Password must be at least 8 characters.");
        } else {
            errorLabel.setText("");
            System.out.println("Go to step 2");
        }
        IN SERVICE ISA
         */
    }

    @FXML
    private void onSignIn() {
        Router.goTo(Screens.SEEKER_PROFILE);
        /*
        if (emailField.getText().isBlank() || passwordField.getText().isBlank()) {
            errorLabel.setText("Please enter your email and password.");
        } else if (!emailField.getText().contains("@")) {
            errorLabel.setText("Enter a valid email.");
        } else {
            errorLabel.setText("");
            System.out.println("Sign in: " + emailField.getText());
        }

         */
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


    private Image loadIcon(String path) {
        return new Image(Objects.requireNonNull(
                getClass().getResource(path), "Icon not found: " + path).toExternalForm());
    }

}