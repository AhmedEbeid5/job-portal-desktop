package com.jobportal.desktop.user.seeker.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class SeekerMessageSentController {

    @FXML private Button doneBtn;

    @FXML
    private void initialize() {
        doneBtn.setOnAction(e -> doneBtn.getScene().getWindow().hide());
    }
}
