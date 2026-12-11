package com.jobportal.desktop.employer.controller;

import static com.jobportal.desktop.common.navigation.Screens.*;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.Job;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

import java.lang.reflect.Method;
import java.text.NumberFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class JobOverview {

    @FXML
    private Label pageTitleLabel;

    @FXML
    private Label breadcrumbSubtitleLabel;

    @FXML
    private HBox statusBannerPane;

    @FXML
    private Label statusBannerLabel;

    @FXML
    private Label jobTitleCardLabel;

    @FXML
    private Label jobMetaLabel;

    @FXML
    private Button changeStatusButton;

    @FXML
    private Label status;

    @FXML
    private Label applicantsCountLabel;

    @FXML
    private Label salaryValueLabel;

    @FXML
    private Label deadlineValueLabel;

    @FXML
    private Label aboutRoleLabel;

    @FXML
    private Label experienceLabel;

    @FXML
    private Label requirementsLabel;

    @FXML
    private Label benefitsLabel;

    @FXML
    private Label manageNoteLabel;

    @FXML
    private Button reviewApplicantsButton;

    @FXML
    private Button activateButton;

    @FXML
    private Button closeJobButton;

    @FXML
    private Button moveToDraftButton;

    @FXML
    private Button backToCompanyJobsButton;

    private Job currentJob;
    private String currentStatus = "DRAFT";

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH)
                    .withZone(ZoneId.systemDefault());

    @FXML
    public void initialize() {
        Object data = Router.getData();
        if (data instanceof Job job) {
            setJob(job);
        } else {
            applyStatus("DRAFT");
        }
    }

    public void setJob(Job job) {
        this.currentJob = job;
        if (job == null) {
            return;
        }

        String title = firstNonBlank(
                invokeString(job, "getTitle", "getJobTitle"),
                "Untitled job"
        );
        String company = firstNonBlank(
                invokeString(job, "getCompanyName", "getCompany"),
                "Northstar"
        );
        String workType = firstNonBlank(
                invokeString(job, "getWorkType"),
                ""
        );
        String jobType = firstNonBlank(
                invokeString(job, "getJobType"),
                ""
        );
        Boolean remote = invokeBoolean(job, "getRemote", "isRemote");
        String modeText = Boolean.TRUE.equals(remote) ? "Remote" : workType;

        pageTitleLabel.setText(title);
        breadcrumbSubtitleLabel.setText(company + " · Job overview");

        jobTitleCardLabel.setText(title);
        jobMetaLabel.setText(buildDotSeparated(company, modeText, jobType));

        Integer applicants = invokeInteger(job, "getApplicationsCount", "getApplicantsCount");
        applicantsCountLabel.setText(String.valueOf(applicants != null ? applicants : 0));

        salaryValueLabel.setText(formatSalary(job));
        deadlineValueLabel.setText(formatDeadline(job));

        String description = invokeString(job, "getDescription");
        if (description != null && !description.isBlank()) {
            aboutRoleLabel.setText(description);
        }

        String category = invokeString(job, "getCategory");
        String experience = invokeString(job, "getExperience", "getExperienceLevel");
        String expLine = buildDotSeparated(
                category,
                (experience != null && !experience.isBlank()) ? experience + " experience" : ""
        );
        if (!expLine.isBlank()) {
            experienceLabel.setText(expLine);
        }

        String requirements = invokeString(job, "getRequirements");
        if (requirements != null && !requirements.isBlank()) {
            requirementsLabel.setText("Requirements: " + requirements);
        }

        String benefits = invokeString(job, "getBenefits");
        if (benefits != null && !benefits.isBlank()) {
            benefitsLabel.setText("Benefits: " + benefits);
        }

        if (manageNoteLabel != null) {
            manageNoteLabel.setText(
                    "Status changes preserve all existing applications. You can only manage jobs assigned to " + company + "."
            );
        }

        String rawStatus = invokeString(job, "getStatus");
        applyStatus(rawStatus != null && !rawStatus.isBlank() ? rawStatus : "DRAFT");
    }

    private static final String BANNER_BLUE_STYLE =
            "-fx-background-color: #EBF1FF; -fx-background-radius: 8.0; -fx-border-color: #DBE6FF; -fx-border-radius: 8.0;";

    private static final String BANNER_RED_STYLE =
            "-fx-background-color: #FEF2F2; -fx-background-radius: 8.0; -fx-border-color: #FECACA; -fx-border-radius: 8.0;";

    private void applyStatus(String newStatus) {
        String normalized = newStatus.trim().toUpperCase(Locale.ROOT);
        this.currentStatus = normalized;

        if (currentJob != null) {
            invokeSetter(currentJob, "setStatus", normalized);
        }

        status.setText(normalized);

        switch (normalized) {
            case "ACTIVE" -> {
                if (statusBannerPane != null) {
                    statusBannerPane.setStyle(BANNER_BLUE_STYLE);
                }
                status.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setText("Your job is live and accepting applications.");
            }
            case "CLOSED" -> {
                if (statusBannerPane != null) {
                    statusBannerPane.setStyle(BANNER_RED_STYLE);
                }
                status.setTextFill(Color.web("#DC2626"));
                statusBannerLabel.setTextFill(Color.web("#DC2626"));
                statusBannerLabel.setText("Your job is live and not accepting applications");
            }
            case "DRAFT" -> {
                if (statusBannerPane != null) {
                    statusBannerPane.setStyle(BANNER_BLUE_STYLE);
                }
                status.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setText("Your job is private, Activate when you are ready.");
            }
            default -> {
                if (statusBannerPane != null) {
                    statusBannerPane.setStyle(BANNER_BLUE_STYLE);
                }
                status.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setTextFill(Color.web("#2563EB"));
                statusBannerLabel.setText("Your job is private, Activate when you are ready.");
            }
        }
    }

    @FXML
    public void handleReviewApplicants(ActionEvent event) {
        if (currentJob != null) {
            Router.goTo(Screens.EMPLOYER_JOB_APPLICANTS, currentJob);
        } else {
            Router.goTo(Screens.EMPLOYER_JOB_APPLICANTS);
        }
    }

    @FXML
    public void handleActivate(ActionEvent event) {
        applyStatus("ACTIVE");
    }

    @FXML
    public void handleCloseJob(ActionEvent event) {
        applyStatus("CLOSED");
    }

    @FXML
    public void handleMoveToDraft(ActionEvent event) {
        applyStatus("DRAFT");
    }

    @FXML
    public void handleChangeStatus(ActionEvent event) {
        String next = switch (currentStatus) {
            case "DRAFT" -> "ACTIVE";
            case "ACTIVE" -> "CLOSED";
            default -> "DRAFT";
        };
        applyStatus(next);
    }

    @FXML
    public void handleBackToCompanyJobs(ActionEvent event) {
        if (currentJob != null) {
            Router.goTo(Screens.EMPLOYER_DASHBOARD, currentJob);
        } else {
            Router.goTo(Screens.EMPLOYER_DASHBOARD);
        }
    }

    private String formatSalary(Job job) {
        Number min = invokeNumber(job, "getSalaryMin", "getMinSalary");
        Number max = invokeNumber(job, "getSalaryMax", "getMaxSalary");
        String currency = firstNonBlank(invokeString(job, "getCurrency"), "USD");
        String period = firstNonBlank(invokeString(job, "getSalaryPeriod", "getPeriod"), "year");

        NumberFormat nf = NumberFormat.getIntegerInstance(Locale.US);
        if (min != null && max != null) {
            return currency + " " + nf.format(min.longValue()) + "–" + nf.format(max.longValue()) + " / " + period.toLowerCase(Locale.ROOT);
        }
        if (min != null) {
            return currency + " " + nf.format(min.longValue()) + " / " + period.toLowerCase(Locale.ROOT);
        }
        String rawSalary = invokeString(job, "getSalary", "getSalaryRange");
        return rawSalary != null && !rawSalary.isBlank() ? rawSalary : "Not specified";
    }

    private String formatDeadline(Job job) {
        Object deadlineObj = invokeAny(job, "getDeadline", "getApplicationDeadline");
        if (deadlineObj == null) {
            return "No deadline";
        }
        if (deadlineObj instanceof Instant instant) {
            return DATE_FORMATTER.format(instant);
        }
        if (deadlineObj instanceof LocalDate localDate) {
            return localDate.format(DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH));
        }
        return deadlineObj.toString();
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
        if (a != null && !a.isBlank()) return a;
        return b != null ? b : "";
    }

    private Object invokeAny(Object target, String... methodNames) {
        for (String name : methodNames) {
            try {
                Method m = target.getClass().getMethod(name);
                return m.invoke(target);
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    private String invokeString(Object target, String... methodNames) {
        Object val = invokeAny(target, methodNames);
        return val != null ? val.toString() : null;
    }

    private Integer invokeInteger(Object target, String... methodNames) {
        Object val = invokeAny(target, methodNames);
        if (val instanceof Integer i) return i;
        if (val instanceof Number n) return n.intValue();
        if (val != null) {
            try {
                return Integer.parseInt(val.toString());
            } catch (NumberFormatException ignored) {
            }
        }
        return null;
    }

    private Number invokeNumber(Object target, String... methodNames) {
        Object val = invokeAny(target, methodNames);
        if (val instanceof Number n) return n;
        if (val != null) {
            try {
                return Long.parseLong(val.toString().replaceAll("[^\\d.-]", ""));
            } catch (NumberFormatException ignored) {
            }
        }
        return null;
    }

    private Boolean invokeBoolean(Object target, String... methodNames) {
        Object val = invokeAny(target, methodNames);
        if (val instanceof Boolean b) return b;
        if (val != null) return Boolean.parseBoolean(val.toString());
        return null;
    }

    private void invokeSetter(Object target, String setterName, Object value) {
        for (Method m : target.getClass().getMethods()) {
            if (m.getName().equals(setterName) && m.getParameterCount() == 1) {
                try {
                    m.invoke(target, value);
                    return;
                } catch (Exception ignored) {
                }
            }
        }
    }
}