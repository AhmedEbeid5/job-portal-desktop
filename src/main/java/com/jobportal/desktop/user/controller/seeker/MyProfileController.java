package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.ProfilePhoto;
import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.ProfileRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class MyProfileController {

    private final ProfileRepository profileRepository;

    @FXML private Button editProfileBtn;
    @FXML private Button photoAndResumeBtn;
    @FXML private Button replaceResumeBtn;
    @FXML private ImageView profileImageView;
    @FXML private Label profileNameLabel;
    @FXML private Label profileJobLabel;
    @FXML private Label locationExpProfileLabel;
    @FXML private Label aboutMeText;
    @FXML private Label jobLabel;
    @FXML private Label locationLAbel;
    @FXML private Label expLevelLabel;
    @FXML private Label portfolioLabel;
    @FXML private Label resumeUploadedLabel;

    public MyProfileController(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @FXML
    private void initialize() {
        editProfileBtn.setOnAction(e -> Router.goTo(Screens.SEEKER_PROFILE_EDIT));
        photoAndResumeBtn.setOnAction(e -> openFilesDialog());
        replaceResumeBtn.setOnAction(e -> openFilesDialog());
        showProfile();
    }

    private void showProfile() {
        Long userId = Router.context().currentUserId();
        User user = profileRepository.findUser(userId);
        Profile profile = user.getProfile() != null ? user.getProfile() : profileRepository.findByUserId(userId);

        String jobTitle = text(profile.getJobTitle(), "Not set");
        String location = text(profile.getLocation(), "Not set");
        String experience = text(profile.getExperienceLevel(), "Not set");
        String resumeName = profile.getResumeName();

        profileNameLabel.setText(text(user.getName(), "Job seeker"));
        profileJobLabel.setText(jobTitle);
        locationExpProfileLabel.setText(location + " \u00b7 " + experience);
        aboutMeText.setText(text(profile.getProfessionalBio(), "No bio yet."));
        jobLabel.setText(jobTitle);
        locationLAbel.setText(location);
        expLevelLabel.setText(experience);
        portfolioLabel.setText(text(profile.getPortfolioWebsite(), "Not set"));
        resumeUploadedLabel.setText(
                resumeName == null || resumeName.isBlank()
                        ? "No resume uploaded"
                        : resumeName + " \u00b7 Uploaded");

        ProfilePhoto.render(profileImageView, profile.getProfilePicture(), 96);
    }

    private void openFilesDialog() {
        DialogHelper.show(Screens.UPDATE_PROFILE_FILE, null);
        showProfile();
    }

    private static String text(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value.trim();
    }
}
