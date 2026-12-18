package com.jobportal.desktop;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.config.AppConfig;
import com.jobportal.desktop.config.AppContext;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.util.Objects;

public class JobifyApp extends Application {
    @Override
    public void start(Stage stage) {
        AppContext context = new AppContext();
        stage.setTitle(AppConfig.APP_NAME);
        stage.getIcons().add(
                new Image(Objects.requireNonNull(
                        getClass().getResourceAsStream(AppConfig.APP_LOGO))));
        Router.init(stage, context);
        Router.start();
    }
}
