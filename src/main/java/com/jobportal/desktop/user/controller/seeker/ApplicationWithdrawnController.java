package com.jobportal.desktop.user.controller.seeker;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.JobApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class ApplicationWithdrawnController {

    @FXML private Button backToAppBtn;
    @FXML private Button doneBtn;

    private JobApplication application;

    @FXML
    private void initialize() {
        backToAppBtn.setOnAction(e -> goToApplications());
        // Done stays on application-details, but swaps the record card for the empty card.
        doneBtn.setOnAction(e -> {
            close();
            Router.goTo(Screens.APPLICATION_DETAILS,
                    (ApplicationDetailsController controller) -> controller.showWithdrawn(application));
        });
    }

    public void setApplication(JobApplication application) {
        this.application = application;
    }

    private void goToApplications() {
        close();
        Router.goTo(Screens.MY_APPLICATIONS);
    }

    private void close() {
        doneBtn.getScene().getWindow().hide();
    }
}
