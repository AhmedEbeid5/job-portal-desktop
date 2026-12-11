package com.jobportal.desktop.user.seeker.controller;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class MyProfileController {

    @FXML private Button editProfileBtn;
    @FXML private Button photoAndResumeBtn;
    @FXML private Button replaceResumeBtn;

    @FXML
    private void initialize() {
        editProfileBtn.setOnAction(e -> Router.goTo(Screens.SEEKER_PROFILE_EDIT));
        photoAndResumeBtn.setOnAction(e -> Router.goTo(Screens.SEEKER_PROFILE_EDIT));
        replaceResumeBtn.setOnAction(e -> openFilesDialog());
    }

    private void openFilesDialog() {
        DialogHelper.show(Screens.UPDATE_PROFILE_FILE, null);
    }
}
