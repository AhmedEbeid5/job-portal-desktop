package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.ProfilePhoto;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.user.repository.ProfileRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

public class FilesReadyController {

    private final ProfileRepository profileRepository;

    @FXML private Button doneBtn;
    @FXML private ImageView myImage;
    @FXML private Label imageNameLabel;
    @FXML private Label resumeNameLabel;

    public FilesReadyController(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @FXML
    private void initialize() {
        doneBtn.setOnAction(e -> {
            close();
            Router.goTo(Screens.SEEKER_PROFILE);
        });
        showSavedFiles();
    }

    private void showSavedFiles() {
        Profile profile = profileRepository.findByUserId(Router.context().currentUserId());
        ProfilePhoto.render(myImage, profile.getProfilePicture(), 80);

        String photoName = profile.getProfilePictureName();
        imageNameLabel.setText(photoName == null || photoName.isBlank()
                ? "No profile photo uploaded"
                : photoName + " \u00b7 Uploaded");

        String resumeName = profile.getResumeName();
        resumeNameLabel.setText(resumeName == null || resumeName.isBlank()
                ? "No resume uploaded"
                : resumeName + " \u00b7 Uploaded");
    }

    private void close() {
        doneBtn.getScene().getWindow().hide();
    }
}
