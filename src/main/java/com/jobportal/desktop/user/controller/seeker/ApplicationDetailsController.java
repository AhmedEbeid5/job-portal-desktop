package com.jobportal.desktop.user.seeker.controller;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ApplicationDetailsController {

    @FXML private Button browseJobsBtn;

    @FXML
    private void initialize() {
        // There is no seeker jobs/discover screen yet; the navbar maps Discover
        // to the same placeholder, so keep both entry points consistent.
        browseJobsBtn.setOnAction(e -> Router.goTo(Screens.SEEKER_PROFILE_EDIT));
    }
}
