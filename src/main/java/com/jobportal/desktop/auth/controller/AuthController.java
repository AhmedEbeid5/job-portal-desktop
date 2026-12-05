package com.jobportal.desktop.auth.controller;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;

public class AuthController {

    @FXML private TextField nameField, emailField, phoneField, visiblePasswordField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;
    @FXML private ImageView eyeIcon;

    private final Image eye = loadIcon("/icons/eye_icon.png");
    private final Image eyeOff = loadIcon("/icons/eye_off_icon.png");

    @FXML
    private void initialize() {
        if (passwordField == null) return;   // not the register screen
        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());
    }

    @FXML
    private void onTogglePassword() {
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
    private void onJobSeeker(){
        Router.goTo(Screens.SEEKER_SIGN_UP);
    }
    private Image loadIcon(String path) {
        return new Image(Objects.requireNonNull(
                getClass().getResource(path), "Icon not found: " + path).toExternalForm());
    }
}