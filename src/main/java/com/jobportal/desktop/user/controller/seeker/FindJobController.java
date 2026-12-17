package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.components.DiscoverJobCardCell;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.config.Sorter;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.user.repository.JobFilters;
import com.jobportal.desktop.user.repository.JobSeekerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FindJobController {
    private static final double CARD_HEIGHT = 270;   // card + the 12px gap under it
    private static final String NEWEST = "Newest first";
    private static final String SALARY = "Highest salary";
    private static final String TITLE = "Title (A-Z)";

    private final JobSeekerRepository repository;

    @FXML private TextField searchField;
    @FXML private ComboBox<String> sortBox;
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

        sortBox.getItems().setAll(NEWEST, SALARY, TITLE);
        sortBox.setValue(NEWEST);
        sortBox.setOnAction(event -> refresh());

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
        sortBox.setValue(NEWEST);
        refresh();
    }

    private void refresh() {
        JobFilters filters = filtersSidebarController.toFilters(searchField.getText());
        List<Job> jobs = new ArrayList<>(repository.searchJobs(filters));
        sortJobs(jobs);
        jobsList.getItems().setAll(jobs);
    }

    private void sortJobs(List<Job> jobs) {
        switch (sortBox.getValue()) {
            case SALARY -> Sorter.sort(jobs, Comparator.comparing(Job::getSalaryMax,
                    Comparator.nullsLast(Comparator.reverseOrder())));
            case TITLE -> Sorter.sort(jobs, Comparator.comparing(Job::getTitle, String.CASE_INSENSITIVE_ORDER));
            default -> Sorter.sort(jobs, Comparator.comparing(Job::getPostedDate,
                    Comparator.nullsLast(Comparator.reverseOrder())));
        }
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