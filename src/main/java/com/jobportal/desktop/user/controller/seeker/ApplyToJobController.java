package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.JobSeekerRepository;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ApplyToJobController {
    private final JobSeekerRepository repository;

    @FXML private Label applyTitle, companyLine, applicantLine, resumeLabel, errorLabel;
    @FXML private Button changeResumeButton, submitButton, submitWithoutButton, cancelButton;
    @FXML private TextArea coverLetterField;

    private Job job;

    public ApplyToJobController(JobSeekerRepository repository) {
        this.repository = repository;
    }

    @FXML
    private void initialize() {
        changeResumeButton.setOnAction(e -> chooseResume());
        submitButton.setOnAction(e -> onSubmit());
        submitWithoutButton.setOnAction(e -> submit(""));
        cancelButton.setOnAction(e -> close());

        User user = Router.context().currentUser();
        applicantLine.setText(user.getName() + " · " + user.getEmail());
        showResumeName();
    }

    /** Called by JobDetailsController right after the dialog is loaded. */
    public void setJob(Job job) {
        this.job = job;
        String company = job.getCompany() == null ? "" : job.getCompany().getName();
        applyTitle.setText("Apply to " + job.getTitle());
        companyLine.setText(company + " · Your application will start as PENDING.");
    }

    private void onSubmit() {
        String coverLetter = coverLetterField.getText().trim();
        if (coverLetter.isEmpty()) {
            showError("Write a cover letter, or choose Submit without a cover letter.");
            return;
        }
        submit(coverLetter);
    }

    private void submit(String coverLetter) {
        User user = Router.context().currentUser();
        Profile profile = user.getProfile();
        if (profile == null || profile.getResumeName() == null || profile.getResumeName().isBlank()) {
            showError("Add a resume before you apply.");
            return;
        }

        JobApplication application = repository.apply(user, job, coverLetter);
        close();
        Platform.runLater(() -> DialogHelper.show(Screens.APPLICATION_SENT_DIALOG,
                (ApplicationSentController controller) -> controller.setApplication(application)));
    }

    private void chooseResume() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose your resume");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Resume", "*.pdf", "*.doc", "*.docx"));

        File file = chooser.showOpenDialog(changeResumeButton.getScene().getWindow());
        if (file == null) return;

        byte[] bytes;
        try {
            bytes = Files.readAllBytes(file.toPath());
        } catch (IOException e) {
            showError("Could not read that file.");
            return;
        }

        User user = Router.context().currentUser();
        Profile profile = user.getProfile();
        if (profile == null) {
            profile = new Profile();
            profile.setUser(user);
            user.setProfile(profile);
        }
        profile.setResume(bytes);
        profile.setResumeName(file.getName());
        profile.setResumeType(documentType(file.getName().toLowerCase()));

        showResumeName();
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);
    }

    private void showResumeName() {
        Profile profile = Router.context().currentUser().getProfile();
        if (profile == null || profile.getResumeName() == null || profile.getResumeName().isBlank()) {
            resumeLabel.setText("No resume uploaded");
        } else {
            resumeLabel.setText(profile.getResumeName());
        }
    }

    private String documentType(String lowerName) {
        if (lowerName.endsWith(".pdf")) return "application/pdf";
        if (lowerName.endsWith(".doc")) return "application/msword";
        return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
        errorLabel.setManaged(true);
    }

    private void close() {
        cancelButton.getScene().getWindow().hide();
    }
}