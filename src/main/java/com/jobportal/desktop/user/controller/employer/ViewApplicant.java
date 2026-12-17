package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.JobApplication;
import com.jobportal.desktop.models.JobApplicationStatus;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.EmployerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.paint.Color;

import java.util.Locale;
import java.util.Optional;

public class ViewApplicant {

    @FXML
    private Label headerSubtitleLabel;

    @FXML
    private Label candidateNameLabel;

    @FXML
    private Label candidateMetaLabel;

    @FXML
    private Label candidateEmailLabel;

    @FXML
    private Label candidatePhoneLabel;

    @FXML
    private Label candidateProfileLabel;

    @FXML
    private Button portfolioButton;

    @FXML
    private Button resumeButton;

    @FXML
    private Label applicantStatusLabel;



    @FXML
    private TextArea employerNotesArea;


    private final EmployerRepository repository;

    private JobApplication currentApplication;
    private String jobTitle = "Job";
    private String companyName = "your company";
    private String currentStatus = "PENDING";

    public ViewApplicant(EmployerRepository repository) {
        this.repository = repository;
    }

    @FXML
    public void initialize() {
        Object data = Router.getData();
        if (!(data instanceof JobApplication application)) {
            showBlankState();
            applyStatusStyle("PENDING");
            return;
        }

        Optional<JobApplication> found = Optional.empty();
        if (application.getId() != null) {
            found = repository.findApplicationById(currentEmployer(), application.getId());
        }
        setApplicant(found.isPresent() ? found.get() : application);
    }

    public void setApplicant(JobApplication application) {
        this.currentApplication = application;
        if (application == null) {
            showBlankState();
            return;
        }

        User applicant = application.getUser();
        Profile profile = applicant != null ? applicant.getProfile() : null;
        String name = applicant != null && applicant.getName() != null && !applicant.getName().isBlank()
                ? applicant.getName()
                : "Applicant";

        jobTitle = application.getJob() != null && application.getJob().getTitle() != null && !application.getJob().getTitle().isBlank()
                ? application.getJob().getTitle()
                : "Job";
        companyName = application.getJob() != null && application.getJob().getCompany() != null
                && application.getJob().getCompany().getName() != null
                && !application.getJob().getCompany().getName().isBlank()
                ? application.getJob().getCompany().getName()
                : "your company";

        headerSubtitleLabel.setText(name + " �� " + jobTitle + " �� " + companyName);
        candidateNameLabel.setText(name);
        candidateMetaLabel.setText(buildDotSeparated(
                profile != null && profile.getJobTitle() != null ? profile.getJobTitle() : "",
                profile != null && profile.getLocation() != null ? profile.getLocation() : "",
                profile != null && profile.getExperienceLevel() != null && !profile.getExperienceLevel().isBlank()
                        ? profile.getExperienceLevel() + " experience"
                        : ""
        ));
        candidateEmailLabel.setText(applicant != null && applicant.getEmail() != null ? applicant.getEmail() : "");
        candidatePhoneLabel.setText(applicant != null && applicant.getMobileNumber() != null ? applicant.getMobileNumber() : "");

        String bio = profile != null && profile.getProfessionalBio() != null ? profile.getProfessionalBio() : "";
        String coverLetter = application.getCoverLetter() != null ? application.getCoverLetter() : "";
        candidateProfileLabel.setText(!bio.isBlank() ? bio : coverLetter);

        String portfolio = profile != null && profile.getPortfolioWebsite() != null && !profile.getPortfolioWebsite().isBlank()
                ? profile.getPortfolioWebsite()
                : "Not provided";
        portfolioButton.setText("Portfolio: " + portfolio);
        String resume = profile != null && profile.getResumeName() != null && !profile.getResumeName().isBlank()
                ? profile.getResumeName()
                : "No resume uploaded";
        resumeButton.setText(resume);

        employerNotesArea.setText(application.getNotes() != null ? application.getNotes() : "");
        employerNotesArea.setEditable(true);
        String status = application.getStatus() != null && !application.getStatus().isBlank() ? application.getStatus() : "PENDING";
        applyStatusStyle(status);
    }

    private void showBlankState() {
        headerSubtitleLabel.setText("No applicant selected");
        candidateNameLabel.setText("Applicant");
        candidateMetaLabel.setText("");
        candidateEmailLabel.setText("");
        candidatePhoneLabel.setText("");
        candidateProfileLabel.setText("Select an applicant from the job applicants list.");
        portfolioButton.setText("Portfolio: Not provided");
        resumeButton.setText("No resume uploaded");
        employerNotesArea.clear();
    }

    private void applyStatusStyle(String status) {
        String normalized = (status == null || status.isBlank())
                ? "PENDING"
                : status.trim().toUpperCase(Locale.ROOT);
        currentStatus = normalized;
        applicantStatusLabel.setText(normalized);
        applicantStatusLabel.setTextFill("REJECTED".equals(normalized)
                ? Color.web("#DC2626")
                : Color.web("#2563EB"));
    }

    @FXML
    private void handleUpdateStatus() {
        if (currentApplication == null || currentApplication.getId() == null) {
            return;
        }
        DialogHelper.show(Screens.UPDATE_STATUS, (UpdateApplicantStatus dialogController) -> {
            dialogController.setApplicantInfo(
                    candidateNameLabel.getText(),
                    jobTitle,
                    UpdateApplicantStatus.parseStatus(currentStatus)
            );
            dialogController.setOnSave(newStatus -> updateApplicationStatus(newStatus.name()));
        });
    }

    @FXML
    private void handleSaveNotes() {
        updateApplicationStatus(currentStatus);
        DialogHelper.show(Screens.NOTES_STATUS, (NotesSavedDialogController dialogController) ->
                dialogController.setApplicantName(candidateNameLabel.getText()));
    }

    @FXML
    private void handleBackToApplicants() {
        if (currentApplication != null && currentApplication.getJob() != null) {
            Router.goTo(Screens.EMPLOYER_JOB_APPLICANTS, currentApplication.getJob());
        } else {
            Router.goTo(Screens.EMPLOYER_JOB_APPLICANTS);
        }
    }

    private void updateApplicationStatus(String status) {
        if (currentApplication == null || currentApplication.getId() == null) {
            return;
        }
        JobApplicationStatus parsed;
        try {
            parsed = JobApplicationStatus.valueOf(status.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            parsed = JobApplicationStatus.PENDING;
        }

        Optional<JobApplication> updated = repository.updateApplicantStatus(
                currentEmployer(),
                currentApplication.getId(),
                parsed,
                employerNotesArea.getText()
        );
        if (updated.isPresent()) {
            currentApplication = updated.get();
            applyStatusStyle(safe(currentApplication.getStatus()));
        }
    }

    private User currentEmployer() {
        if (!Router.context().isSignedIn()) {
            return null;
        }
        return Router.context().currentUser();
    }

    private String buildDotSeparated(String... parts) {
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (part != null && !part.isBlank()) {
                if (!sb.isEmpty()) {
                    sb.append(" · ");
                }
                sb.append(part.trim());
            }
        }
        return sb.toString();
    }

    private String firstNonBlank(String a, String b) {
        return (a != null && !a.isBlank()) ? a : b;
    }

    private String safe(String value) {
        return value != null ? value : "";
    }
}
