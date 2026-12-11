package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;


public class ProfileEditController {

    @FXML private Button saveChangesBtn;
    @FXML private Button cancelBtn;
    @FXML private Button uploadPhotoBtn;
    @FXML private Button uploadResumeBtn;
    @FXML private TextField expLevelTextField;

    @FXML
    private void initialize() {
        saveChangesBtn.setOnAction(e -> onSave());
        cancelBtn.setOnAction(e -> onCancel());
        uploadPhotoBtn.setOnAction(e -> openFilesDialog());
        uploadResumeBtn.setOnAction(e -> openFilesDialog());
        expLevelTextField.setOnMouseClicked(e -> chooseExperienceLevel());
    }

    private void onSave() {
        DialogHelper.show(Screens.PROFILE_UPDATED, null);
    }

    private void onCancel() {
        DialogHelper.show(Screens.LEAVE_WITHOUT_SAVING, null);
    }

    private void openFilesDialog() {
        DialogHelper.show(Screens.UPDATE_PROFILE_FILE, null);
    }

    private void chooseExperienceLevel() {
        ExperienceLevelController dialog =
                DialogHelper.show(Screens.EXPERIENCE_LEVEL, null);
        if (dialog != null && dialog.getSelectedLevel() != null) {
            expLevelTextField.setText(dialog.getSelectedLevel());
        }
    }
}
