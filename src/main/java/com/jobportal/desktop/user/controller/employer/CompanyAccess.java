package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;

public class CompanyAccess {

    @FXML
    private void handleContactAdmin() {
        Router.goTo(Screens.EMPLOYER_CONTACT);
    }

    @FXML
    private void handleSignInAgain() {
        Router.goTo(Screens.SIGN_IN);
    }
}
