package com.jobportal.desktop.user.seeker.controller;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Screens;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.Locale;


public class UpdateProfileFileController {

    @FXML private TextField profilePhotoTextField;
    @FXML private TextField resumeTextField;
    @FXML private Button uploadBtn;
    @FXML private Button chooseDiffBtn;
    @FXML private Button cancelBtn;

    private boolean supportedSelection;

    @FXML
    private void initialize() {
        uploadBtn.setOnAction(e -> onUpload());
        chooseDiffBtn.setOnAction(e -> chooseFile());
        cancelBtn.setOnAction(e -> close());
    }

    private void chooseFile() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose a profile photo or resume");
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter(
                        "Profile files", "*.png", "*.jpg", "*.jpeg", "*.pdf", "*.doc", "*.docx"),
                new FileChooser.ExtensionFilter("All files", "*.*"));

        File file = chooser.showOpenDialog(chooseDiffBtn.getScene().getWindow());
        if (file == null) return;

        String name = file.getName();
        String lower = name.toLowerCase(Locale.ROOT);
        boolean image = lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg");
        boolean document = lower.endsWith(".pdf") || lower.endsWith(".doc") || lower.endsWith(".docx");
        supportedSelection = image || document;

        if (image) {
            profilePhotoTextField.setText(name + " · Selected");
        } else if(document){
            resumeTextField.setText(name + " · Selected");
        }
        else{
            close();
            profilePhotoTextField.clear();
            resumeTextField.clear();
            DialogHelper.show(Screens.UPDATE_FILE_FAILED, null);
        }
    }

    private void onUpload() {
        close();
        String next = supportedSelection ? Screens.FILES_READY : Screens.UPDATE_FILE_FAILED;
        Platform.runLater(() -> DialogHelper.show(next, null));
    }

    private void close() {
        cancelBtn.getScene().getWindow().hide();
    }
}
