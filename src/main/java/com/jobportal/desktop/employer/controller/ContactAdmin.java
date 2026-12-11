package com.jobportal.desktop.employer.controller;

import com.jobportal.desktop.common.navigation.Router;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import static com.jobportal.desktop.common.navigation.Screens.*;

import static com.jobportal.desktop.common.navigation.Screens.EMPLOYER_DASHBOARD;

public class ContactAdmin {

    @FXML
    private Button cancel;
    public void cancel() {
        Router.goTo(EMPLOYER_DASHBOARD);
    }
}
