package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.DiscoverJobCardCell;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.user.repository.JobFilters;
import com.jobportal.desktop.user.repository.JobSeekerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class FindJobController {
    private static final double CARD_HEIGHT = 270;   // card + the 12px gap under it

    private final JobSeekerRepository repository;

    @FXML private TextField searchField;
    @FXML private ListView<Job> jobsList;
    @FXML private FiltersSidebarController filtersSidebarController;   // fx:id "filtersSidebar" + "Controller"

    public FindJobController(JobSeekerRepository repository) {
        this.repository = repository;
    }

    @FXML
    private void initialize() {
        if (Router.context().isSignedIn()) {
            repository.loadSavedJobs(Router.context().currentUser());
        }
        filtersSidebarController.setOptions(repository.findJobs(""));
        filtersSidebarController.setOnApply(this::refresh);

        jobsList.setFixedCellSize(CARD_HEIGHT);
        jobsList.setCellFactory(list -> new DiscoverJobCardCell(this::isSaved, this::onView, this::onSave));

        Label placeholder = new Label("No jobs match your search");
        placeholder.getStyleClass().add("muted");
        jobsList.setPlaceholder(placeholder);

        refresh();
    }

    @FXML
    private void onSearch() {
        refresh();
    }

    @FXML
    private void onClear() {
        searchField.clear();
        filtersSidebarController.reset();
        refresh();
    }

    private void refresh() {
        JobFilters filters = filtersSidebarController.toFilters(searchField.getText());
        List<Job> jobs = repository.searchJobs(filters);
        jobsList.getItems().setAll(jobs);
    }

    private boolean isSaved(Job job) {
        return Router.context().isSignedIn()
                && repository.isSaved(Router.context().currentUser(), job);
    }

    private void onView(Job job) {
        if ("CLOSED".equals(job.getStatus())) {
            Router.goTo(Screens.JOB_DETAILS_CLOSED, job);
        } else {
            Router.goTo(Screens.JOB_DETAILS, job);
        }
    }

    private void onSave(Job job) {
        if (!Router.context().isSignedIn()) {
            Router.goTo(Screens.SIGN_IN);
            return;
        }
        repository.toggleSaved(Router.context().currentUser(), job);
        jobsList.refresh();
    }
}