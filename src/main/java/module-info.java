module com.jobportal.desktop {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.jobportal.desktop to javafx.fxml;
    opens com.jobportal.desktop.auth.controller to javafx.fxml;
    opens com.jobportal.desktop.user.admin.controller to javafx.fxml;
    opens com.jobportal.desktop.user.seeker.controller to javafx.fxml;
    opens com.jobportal.desktop.employer.controller to javafx.fxml;
    exports com.jobportal.desktop;
}
