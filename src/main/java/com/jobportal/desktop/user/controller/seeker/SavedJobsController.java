package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.user.repository.SavedJobRepository;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.OverrunStyle;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class SavedJobsController {

    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.US).withZone(ZoneId.systemDefault());

    private final SavedJobRepository savedJobRepository;

    @FXML private ScrollPane savedScroll;
    @FXML private VBox savedList;
    @FXML private VBox contentVbox;
    @FXML private Button browseJobsBtn;

    public SavedJobsController(SavedJobRepository savedJobRepository) {
        this.savedJobRepository = savedJobRepository;
    }

    @FXML
    private void initialize() {
        browseJobsBtn.setOnAction(e -> Router.goTo(Screens.FIND_JOBS));
        loadSavedJobs();
    }

    public void loadSavedJobs() {
        List<Job> jobs = Router.context().isSignedIn()
                ? savedJobRepository.findByUserId(Router.context().currentUserId())
                : List.of();
        savedList.getChildren().clear();
        for (Job job : jobs) {
            savedList.getChildren().add(card(job));
        }
        showState(!jobs.isEmpty());
    }

    private void showState(boolean hasSavedJobs) {
        savedScroll.setVisible(hasSavedJobs);
        savedScroll.setManaged(hasSavedJobs);
        contentVbox.setVisible(!hasSavedJobs);
        contentVbox.setManaged(!hasSavedJobs);
    }

    private VBox card(Job job) {
        Company company = job.getCompany();
        String companyName = company == null || company.getName() == null ? "—" : company.getName();

        Label companyLabel = new Label(companyName);
        companyLabel.getStyleClass().add("muted-small");

        Label title = new Label(orDash(job.getTitle()));
        title.getStyleClass().add("job-card-title");
        title.setWrapText(true);
        title.setTextOverrun(OverrunStyle.ELLIPSIS);

        Label meta = new Label(metaText(job, companyName));
        meta.getStyleClass().add("muted");
        meta.setWrapText(true);

        VBox left = new VBox(4, companyLabel, title, meta);
        left.setMinWidth(0);
        HBox.setHgrow(left, Priority.ALWAYS);

        Label salary = new Label(salaryText(job));
        salary.getStyleClass().add("job-card-salary");
        Label unit = new Label(salaryUnit(job));
        unit.getStyleClass().add("muted-small");
        VBox salaryBox = new VBox(2, salary, unit);
        salaryBox.setAlignment(Pos.TOP_RIGHT);
        salaryBox.setMinWidth(Region.USE_PREF_SIZE);

        HBox header = new HBox(16, left, salaryBox);
        header.setAlignment(Pos.TOP_LEFT);

        HBox badges = new HBox(8);
        addBadge(badges, job.getJobType());
        addBadge(badges, job.getWorkType());
        addBadge(badges, job.getExperienceLevel());
        if (Boolean.TRUE.equals(job.getFeatured())) addBadge(badges, "Featured");
        if (Boolean.TRUE.equals(job.getUrgent())) addBadge(badges, "Urgent");
        if (Boolean.TRUE.equals(job.getRemote())) addBadge(badges, "Remote");

        Label description = new Label(orDash(job.getDescription()));
        description.getStyleClass().add("muted");
        description.setWrapText(true);

        Label applications = new Label("Applications " + (job.getApplicationsCount() == null ? "0" : job.getApplicationsCount()));
        applications.getStyleClass().add("muted-small");
        Label closes = new Label(closesText(job.getApplicationDeadline()));
        closes.getStyleClass().add("muted-small");
        HBox info = new HBox(6, applications, closes);
        info.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button viewDetails = new Button("View details");
        viewDetails.getStyleClass().add("btn-primary");
        viewDetails.setPrefWidth(160);
        viewDetails.setPrefHeight(44);
        viewDetails.setOnAction(e -> Router.goTo(Screens.JOB_DETAILS, job));

        Button remove = new Button("Remove saved job");
        remove.getStyleClass().add("btn-outline");
        remove.setPrefWidth(160);
        remove.setPrefHeight(44);
        remove.setOnAction(e -> openRemoveDialog(job));

        HBox actions = new HBox(12, info, spacer, viewDetails, remove);
        actions.setAlignment(Pos.CENTER_LEFT);

        VBox card = new VBox(16, header, badges, description, actions);
        card.getStyleClass().add("card");
        card.setMaxWidth(Double.MAX_VALUE);
        return card;
    }

    private void openRemoveDialog(Job job) {
        DialogHelper.show(Screens.REMOVE_SAVED_JOB, (RemoveSavedJobController c) -> {
            c.setJob(job);
            c.setOnRemoved(this::loadSavedJobs);
        });
    }

    private static void addBadge(HBox row, String text) {
        if (text == null || text.isBlank()) return;
        Label badge = new Label(text.trim());
        badge.getStyleClass().add("pill-soft");
        row.getChildren().add(badge);
    }

    private static String metaText(Job job, String companyName) {
        String location = orDash(job.getLocation());
        String workType = value(job.getWorkType());
        String base = companyName + " · " + location;
        return workType.isEmpty() ? base : base + " · " + workType;
    }

    private static String salaryText(Job job) {
        BigDecimal min = job.getSalaryMin();
        BigDecimal max = job.getSalaryMax();
        if (min == null && max == null) return "—";
        NumberFormat fmt = NumberFormat.getIntegerInstance(Locale.US);
        String currency = value(job.getSalaryCurrency());
        String symbol = currency.isEmpty() ? "" : (currency.equalsIgnoreCase("USD") ? "$" : currency + " ");
        if (min != null && max != null) return symbol + fmt.format(min) + " - " + symbol + fmt.format(max);
        BigDecimal one = min != null ? min : max;
        return symbol + fmt.format(one);
    }

    private static String salaryUnit(Job job) {
        String period = value(job.getSalaryPeriod());
        return period.isEmpty() ? "" : "/ " + period.toLowerCase(Locale.ROOT);
    }

    private static String closesText(Instant deadline) {
        return "· Closes " + (deadline == null ? "—" : DATE_FMT.format(deadline.atZone(ZoneId.systemDefault())));
    }

    private static String orDash(String value) {
        return value == null || value.isBlank() ? "—" : value.trim();
    }

    private static String value(String value) {
        return value == null ? "" : value.trim();
    }
}
