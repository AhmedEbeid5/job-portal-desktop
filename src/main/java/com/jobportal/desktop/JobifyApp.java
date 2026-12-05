package com.jobportal.desktop;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.config.AppConfig;
import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

public class JobifyApp extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle(AppConfig.APP_NAME);
        Router.init(stage);
        Router.start();
    }
}
