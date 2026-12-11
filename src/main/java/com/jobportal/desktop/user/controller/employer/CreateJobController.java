package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;

public class CreateJobController {

    @FXML
    private void handleCancel() {
        Router.goTo(Screens.EMPLOYER_DASHBOARD);
    }

    @FXML
    private void handleSaveDraft() {
        // (Object) null clears the previous navigation data so the overview opens as a new draft
        Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, (Object) null);
    }
}
