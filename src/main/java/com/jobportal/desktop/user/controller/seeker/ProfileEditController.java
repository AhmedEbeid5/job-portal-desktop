package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.ProfilePhoto;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.user.repository.ProfileRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

public class ProfileEditController {

    private final ProfileRepository profileRepository;

    @FXML private Button saveChangesBtn;
    @FXML private Button cancelBtn;
    @FXML private Button uploadPhotoBtn;
    @FXML private Button uploadResumeBtn;
    @FXML private TextField jobTitleTextField;
    @FXML private TextField locatonTextField;
    @FXML private TextField expLevelTextField;
    @FXML private TextField portfolioTextField;
    @FXML private TextField bioTextField;
    @FXML private ImageView profileImageView;
    @FXML private Label resumeNameLabel;

    public ProfileEditController(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @FXML
    private void initialize() {
        saveChangesBtn.setOnAction(e -> onSave());
        cancelBtn.setOnAction(e -> onCancel());
        uploadPhotoBtn.setOnAction(e -> openFilesDialog());
        uploadResumeBtn.setOnAction(e -> openFilesDialog());
        expLevelTextField.setOnMouseClicked(e -> chooseExperienceLevel());
        loadProfile();
    }

    private void loadProfile() {
        Profile profile = profileRepository.findByUserId(Router.context().currentUserId());
        jobTitleTextField.setText(value(profile.getJobTitle()));
        locatonTextField.setText(value(profile.getLocation()));
        expLevelTextField.setText(value(profile.getExperienceLevel()));
        portfolioTextField.setText(value(profile.getPortfolioWebsite()));
        bioTextField.setText(value(profile.getProfessionalBio()));
        resumeNameLabel.setText(
                profile.getResumeName() == null || profile.getResumeName().isBlank()
                        ? "No resume uploaded yet."
                        : profile.getResumeName());
        ProfilePhoto.render(profileImageView, profile.getProfilePicture(), 80);
    }

    private void onSave() {
        profileRepository.updateDetails(
                Router.context().currentUserId(),
                trimmed(jobTitleTextField),
                trimmed(locatonTextField),
                trimmed(expLevelTextField),
                trimmed(bioTextField),
                trimmed(portfolioTextField));
        DialogHelper.show(Screens.PROFILE_UPDATED, null);
    }

    private void onCancel() {
        DialogHelper.show(Screens.LEAVE_WITHOUT_SAVING, null);
    }

    private void openFilesDialog() {
        DialogHelper.show(Screens.UPDATE_PROFILE_FILE, null);
        loadProfile();
    }

    private void chooseExperienceLevel() {
        ExperienceLevelController dialog = DialogHelper.show(Screens.EXPERIENCE_LEVEL, null);
        if (dialog != null && dialog.getSelectedLevel() != null) {
            expLevelTextField.setText(dialog.getSelectedLevel());
        }
    }

    private static String value(String value) {
        return value == null ? "" : value;
    }

    private static String trimmed(TextField field) {
        return field.getText() == null ? "" : field.getText().trim();
    }
}
