package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.ProfilePhoto;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
// import com.jobportal.desktop.data.ProfileSession;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;


public class MyProfileController {

    @FXML private Button editProfileBtn;
    @FXML private Button photoAndResumeBtn;
    @FXML private Button replaceResumeBtn;
    @FXML private ImageView profileImageView;
    @FXML private Label profileNameLabel;
    @FXML private Label profileJobLabel;
    @FXML private Label locationExpProfileLabel;
    @FXML private Label aboutMeTextField;
    @FXML private Label jobLabel;
    @FXML private Label locationLAbel;
    @FXML private Label expLevelLabel;
    @FXML private Label portfolioLabel;
    @FXML private Label resumeUploadedLabel;

    @FXML
    private void initialize() {
        editProfileBtn.setOnAction(e -> Router.goTo(Screens.SEEKER_PROFILE_EDIT));
        photoAndResumeBtn.setOnAction(e -> openFilesDialog());
        replaceResumeBtn.setOnAction(e -> openFilesDialog());
        showProfile();
    }

    /** Fills the screen from the shared, in-memory profile state. */
    private void showProfile() {
//        User user = ProfileSession.user();
//        Profile profile = ProfileSession.profile();
//
//        String jobTitle = text(profile.getJobTitle(), "Not set");
//        String location = text(profile.getLocation(), "Not set");
//        String experience = text(profile.getExperienceLevel(), "Not set");
//        String resumeName = profile.getResumeName();
//
//        profileNameLabel.setText(text(user.getName(), "Job seeker"));
//        profileJobLabel.setText(jobTitle);
//        locationExpProfileLabel.setText(location + " \u00b7 " + experience);
//        aboutMeTextField.setText(text(profile.getProfessionalBio(), "No bio yet."));
//        jobLabel.setText(jobTitle);
//        locationLAbel.setText(location);
//        expLevelLabel.setText(experience);
//        portfolioLabel.setText(text(profile.getPortfolioWebsite(), "Not set"));
//        resumeUploadedLabel.setText(
//                resumeName == null || resumeName.isBlank()
//                        ? "No resume uploaded"
//                        : resumeName + " \u00b7 Uploaded");
//
//        ProfilePhoto.render(profileImageView, profile.getProfilePicture(), 96);
    }

    private void openFilesDialog() {
        DialogHelper.show(Screens.UPDATE_PROFILE_FILE, null);
        // Re-read in case a file was replaced (or the user cancelled).
        showProfile();
    }

    private static String text(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value.trim();
    }
}
