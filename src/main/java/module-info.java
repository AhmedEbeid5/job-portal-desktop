module com.jobportal.desktop {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.jobportal.desktop to javafx.fxml;
    opens com.jobportal.desktop.auth.controller to javafx.fxml;
    opens com.jobportal.desktop.user.controller.admin to javafx.fxml;
    opens com.jobportal.desktop.user.controller.seeker to javafx.fxml;
    opens com.jobportal.desktop.user.controller.employer to javafx.fxml;
    opens com.jobportal.desktop.common.components to javafx.fxml;

    exports com.jobportal.desktop;
}
