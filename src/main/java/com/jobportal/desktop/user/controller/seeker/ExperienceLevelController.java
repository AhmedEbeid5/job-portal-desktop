package com.jobportal.desktop.user.controller.seeker;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ExperienceLevelController {

    @FXML private Button entryBtn;
    @FXML private Button midBtn;
    @FXML private Button seniorBtn;
    @FXML private Button cancelBtn;

    private String selectedLevel;

    @FXML
    private void initialize() {
        entryBtn.setOnAction(e -> choose("Entry-level"));
        midBtn.setOnAction(e -> choose("Mid-level"));
        seniorBtn.setOnAction(e -> choose("Senior"));
        cancelBtn.setOnAction(e -> close());
    }

    public String getSelectedLevel() {
        return selectedLevel;
    }

    private void choose(String level) {
        selectedLevel = level;
        close();
    }

    private void close() {
        cancelBtn.getScene().getWindow().hide();
    }
}
