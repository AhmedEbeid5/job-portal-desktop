package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.user.repository.ProfileRepository;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Locale;

public class UpdateProfileFileController {

    private final ProfileRepository profileRepository;

    @FXML private TextField profilePhotoTextField;
    @FXML private TextField resumeTextField;
    @FXML private Button uploadBtn;
    @FXML private Button chooseDiffBtn;
    @FXML private Button cancelBtn;

    private byte[] selectedPhoto;
    private String selectedPhotoName;
    private String selectedPhotoType;
    private byte[] selectedResume;
    private String selectedResumeName;
    private String selectedResumeType;
    private boolean supportedSelection;

    public UpdateProfileFileController(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @FXML
    private void initialize() {
        uploadBtn.setOnAction(e -> onUpload());
        chooseDiffBtn.setOnAction(e -> chooseFile());
        cancelBtn.setOnAction(e -> close());

        Profile profile = profileRepository.findByUserId(Router.context().currentUserId());
        if (notBlank(profile.getProfilePictureName())) {
            profilePhotoTextField.setText(profile.getProfilePictureName() + " \u00b7 Current");
        }
        if (notBlank(profile.getResumeName())) {
            resumeTextField.setText(profile.getResumeName() + " \u00b7 Current");
        }
    }

    private void chooseFile() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose a profile photo or resume");
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Profile files", "*.png", "*.jpg", "*.jpeg", "*.pdf", "*.doc", "*.docx"),
                new FileChooser.ExtensionFilter("All files", "*.*"));

        File file = chooser.showOpenDialog(chooseDiffBtn.getScene().getWindow());
        if (file == null) return;

        String name = file.getName();
        String lower = name.toLowerCase(Locale.ROOT);
        boolean image = lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg");
        boolean document = lower.endsWith(".pdf") || lower.endsWith(".doc") || lower.endsWith(".docx");

        if (image) {
            byte[] bytes = read(file);
            if (bytes == null) {
                fail();
                return;
            }
            selectedPhoto = bytes;
            selectedPhotoName = name;
            selectedPhotoType = lower.endsWith(".png") ? "image/png" : "image/jpeg";
            supportedSelection = true;
            profilePhotoTextField.setText(name + " \u00b7 Selected");
        } else if (document) {
            byte[] bytes = read(file);
            if (bytes == null) {
                fail();
                return;
            }
            selectedResume = bytes;
            selectedResumeName = name;
            selectedResumeType = documentType(lower);
            supportedSelection = true;
            resumeTextField.setText(name + " \u00b7 Selected");
        } else {
            fail();
        }
    }

    private void onUpload() {
        Long userId = Router.context().currentUserId();
        if (supportedSelection) {
            if (selectedPhoto != null) {
                profileRepository.updatePhoto(userId, selectedPhoto, selectedPhotoName, selectedPhotoType);
            }
            if (selectedResume != null) {
                profileRepository.updateResume(userId, selectedResume, selectedResumeName, selectedResumeType);
            }
        }

        close();
        String next = supportedSelection ? Screens.FILES_READY : Screens.UPDATE_FILE_FAILED;
        Platform.runLater(() -> DialogHelper.show(next, null));
    }

    private void fail() {
        supportedSelection = false;
        close();
        Platform.runLater(() -> DialogHelper.show(Screens.UPDATE_FILE_FAILED, null));
    }

    private static byte[] read(File file) {
        try {
            return Files.readAllBytes(file.toPath());
        } catch (IOException ex) {
            return null;
        }
    }

    private static String documentType(String lower) {
        if (lower.endsWith(".pdf")) return "application/pdf";
        if (lower.endsWith(".doc")) return "application/msword";
        return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
    }

    private static boolean notBlank(String value) {
        return value != null && !value.isBlank();
    }

    private void close() {
        cancelBtn.getScene().getWindow().hide();
    }
}
