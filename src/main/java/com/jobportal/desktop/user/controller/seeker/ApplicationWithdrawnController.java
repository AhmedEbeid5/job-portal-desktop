package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.config.AppContext;
import com.jobportal.desktop.models.JobApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ApplicationWithdrawnController {

    private final AppContext context;

    @FXML private Button backToAppBtn;
    @FXML private Button doneBtn;
    @FXML private Label messageLabel;

    private JobApplication application;

    public ApplicationWithdrawnController(AppContext context) {
        this.context = context;
    }

    @FXML
    private void initialize() {
        backToAppBtn.setOnAction(e -> goToApplications());
        doneBtn.setOnAction(e -> {
            close();
            Router.goTo(Screens.APPLICATION_DETAILS,
                    (ApplicationDetailsController controller) -> controller.showWithdrawn(application));
        });
    }

    public void setApplication(JobApplication application) {
        this.application = application;
    }

    public void setRemoved(boolean removed) {
        if (messageLabel != null && !removed) {
            messageLabel.setText("This application could not be withdrawn because it was no longer found.");
        }
    }

    private void goToApplications() {
        close();
        Router.goTo(Screens.MY_APPLICATIONS);
    }

    private void close() {
        doneBtn.getScene().getWindow().hide();
    }
}
