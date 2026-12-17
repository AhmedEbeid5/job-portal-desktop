package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.user.repository.JobFilters;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class FiltersSidebarController {



    @FXML private ComboBox<String> locationFilter, categoryFilter, jobTypeFilter,
            workTypeFilter, experienceFilter;

    private Runnable onApply = () -> {};

    @FXML
    private void initialize() {

    }

    @FXML
    private void onApplyFilters() {
        onApply.run();
    }

    public void setOnApply(Runnable onApply) {
        this.onApply = onApply;
    }

    /** Fills the dropdowns with the values that exist in the jobs. */
    public void setOptions(List<Job> jobs) {
        HashSet<String> locations = new HashSet<>();
        HashSet<String> categories = new HashSet<>();
        HashSet<String> jobTypes = new HashSet<>();
        HashSet<String> workTypes = new HashSet<>();
        HashSet<String> levels = new HashSet<>();

        for (Job job : jobs) {
            addIfPresent(locations, job.getLocation());
            addIfPresent(categories, job.getCategory());
            addIfPresent(jobTypes, job.getJobType());
            addIfPresent(workTypes, job.getWorkType());
            addIfPresent(levels, job.getExperienceLevel());
        }

        fill(locationFilter, locations);
        fill(categoryFilter, categories);
        fill(jobTypeFilter, jobTypes);
        fill(workTypeFilter, workTypes);
        fill(experienceFilter, levels);
    }

    // a set ignores duplicates by itself, so no contains() check is needed
    private void addIfPresent(HashSet<String> values, String value) {
        if (value != null && !value.isBlank()) {
            values.add(value);
        }
    }

    // a HashSet has no order, so copy it to a list and sort it before showing it
    private void fill(ComboBox<String> combo, HashSet<String> values) {
        List<String> sorted = new ArrayList<>(values);
        Collections.sort(sorted);
        combo.getItems().setAll(sorted);
    }

    public void reset() {
        locationFilter.setValue(null);
        categoryFilter.setValue(null);
        jobTypeFilter.setValue(null);
        workTypeFilter.setValue(null);
        experienceFilter.setValue(null);
    }

    public JobFilters toFilters(String keyword) {
        return new JobFilters(keyword,
                locationFilter.getValue(),
                categoryFilter.getValue(),
                jobTypeFilter.getValue(),
                workTypeFilter.getValue(),
                experienceFilter.getValue());
    }
}