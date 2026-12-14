package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class CreateJobController {

    @FXML private TextField jobTitleField;
    @FXML private TextField locationField;
    @FXML private ComboBox<String> workTypeCombo;
    @FXML private CheckBox featuredCheck;

    @FXML
    private void handleCancel() {
        Router.goTo(Screens.EMPLOYER_DASHBOARD);
    }

    @FXML
    private void handleSaveDraft() {
        if (featuredCheck != null && featuredCheck.isSelected()) {
            Job job = new Job();
            String title = jobTitleField != null ? jobTitleField.getText().trim() : "";
            String location = locationField != null ? locationField.getText().trim() : "";
            String workType = workTypeCombo != null ? workTypeCombo.getValue() : "Hybrid";

            job.setTitle(title.isEmpty() ? "New Featured Job" : title);
            job.setLocation(location.isEmpty() ? "Washington, DC" : location);
            job.setWorkType(workType != null ? workType : "Hybrid");
            job.setFeatured(true);

            Router.goTo(Screens.EMPLOYER_PAYMENT, job);
            return;
        }
        // (Object) null clears the previous navigation data so the overview opens as a new draft
        Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, (Object) null);
    }
}