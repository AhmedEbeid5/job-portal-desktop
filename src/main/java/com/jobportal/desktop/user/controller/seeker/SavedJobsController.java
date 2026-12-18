package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.DiscoverJobCardCell;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.JobSeekerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;

public class SavedJobsController {
    private static final double CARD_HEIGHT = 270;

    private final JobSeekerRepository repository;

    @FXML private Button browseJobsBtn;
    @FXML private VBox emptyStateBox;
    @FXML private ListView<Job> savedJobsList;

    public SavedJobsController(JobSeekerRepository repository) {
        this.repository = repository;
    }

    @FXML
    private void initialize() {
        browseJobsBtn.setOnAction(e -> Router.goTo(Screens.FIND_JOBS));

        savedJobsList.setFixedCellSize(CARD_HEIGHT);
        savedJobsList.setCellFactory(list -> new DiscoverJobCardCell(this::isSaved, this::onView, this::onSave));

        refresh();
    }

    private void refresh() {
        if (!Router.context().isSignedIn()) {
            showEmpty(true);
            savedJobsList.getItems().clear();
            return;
        }

        User user = Router.context().currentUser();
        if (user.getSavedJobs().isEmpty()) {
            repository.loadSavedJobs(user);
        }

        List<Job> jobs = new ArrayList<>(user.getSavedJobs());
        savedJobsList.getItems().setAll(jobs);
        showEmpty(jobs.isEmpty());
    }

    private boolean isSaved(Job job) {
        return Router.context().isSignedIn()
                && repository.isSaved(Router.context().currentUser(), job);
    }

    private void onView(Job job) {
        Router.goTo(Screens.JOB_DETAILS, job);
    }

    private void onSave(Job job) {
        if (!Router.context().isSignedIn()) {
            Router.goTo(Screens.SIGN_IN);
            return;
        }
        repository.toggleSaved(Router.context().currentUser(), job);
        refresh();
    }

    private void showEmpty(boolean empty) {
        emptyStateBox.setVisible(empty);
        emptyStateBox.setManaged(empty);
        savedJobsList.setVisible(!empty);
        savedJobsList.setManaged(!empty);
    }
}
