package com.jobportal.desktop.user.controller.seeker;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class FindJobsController {

    @FXML private TextField searchField;
    @FXML private Button searchButton;
    @FXML private Button clearButton;
    @FXML private VBox jobsList;
    @FXML private Button completeProfileButton;
    @FXML private Button browseClosedButton;

    @FXML
    private void initialize() {
        // Part 2: load jobs into jobsList and wire actions
    }
}