package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.JobApplicationCell;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.data.JobApplicationDataSource;
import com.jobportal.desktop.models.JobApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.Comparator;
import java.util.List;

public class MyApplicationController {

    /** Demo login (AuthResponseFactory) signs in user 3, "Ahmed Ebeid". */
    private static final Long SIGNED_IN_USER_ID = 3L;

    private final JobApplicationDataSource applicationDataSource;

    public MyApplicationController(JobApplicationDataSource applicationDataSource) {
        this.applicationDataSource = applicationDataSource;
    }

    private static final Comparator<JobApplication> NEWEST_FIRST =
            Comparator.comparing(JobApplication::getAppliedAt,
                    Comparator.nullsLast(Comparator.reverseOrder()));

    @FXML private ListView<JobApplication> applicationsList;

    private final ObservableList<JobApplication> applications = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        if (applicationsList == null) return;
        initList();
    }

    private void initList() {
        applicationsList.setItems(applications);
        applicationsList.setCellFactory(lv -> new JobApplicationCell(this::openApplication));

        Label placeholder = new Label("You haven't applied to any jobs yet");
        placeholder.getStyleClass().add("muted");
        applicationsList.setPlaceholder(placeholder);

        applicationsList.setSelectionModel(null);
        loadApplications();
    }

    private void loadApplications() {
        // Seed data lives in JobApplicationDataSourceInMemoryImplementation.
        // Real call will be: jobApplicationService.findByUserId(currentUserId);
        List<JobApplication> mine = applicationDataSource.findByUserId(SIGNED_IN_USER_ID);
        mine.sort(NEWEST_FIRST);
        applications.setAll(mine);
    }

    private void openApplication(JobApplication application) {
        Router.goTo(Screens.APPLICATION_DETAILS, application);
    }
}
