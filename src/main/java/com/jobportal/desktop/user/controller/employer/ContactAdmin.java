package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import static com.jobportal.desktop.common.navigation.Screens.EMPLOYER_DASHBOARD;
import static com.jobportal.desktop.common.navigation.Screens.SEEKER_MESSAGE_SENT;

public class ContactAdmin {

    @FXML
    private Button cancel;
    public void cancel() {
        Router.goTo(EMPLOYER_DASHBOARD);
    }

    @FXML
    public void send() {
        DialogHelper.show(SEEKER_MESSAGE_SENT, null);
    }
}
