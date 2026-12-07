package com.jobportal.desktop.common.navigation;

import com.jobportal.desktop.common.components.Navbar;
import com.jobportal.desktop.config.ThemeConfig;
import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class Router {
    private static Scene scene;
    private static final BorderPane shell = new BorderPane();

    private Router() {}

    public static void init(Stage stage) {
        scene = new Scene(shell, 1280, 700);   // starting size only
        stage.setMinWidth(1280);
        stage.setMinHeight(700);
        ThemeConfig.apply(scene);
        stage.setScene(scene);
        stage.show();
    }

    public static void start() {
        goToFullScreen("/com/jobportal/desktop/common/dialogs/Admin/CompanyLogo.fxml");
    }

    // Screen with navbar
    public static void goTo(String fxmlPath) {
        Parent content = load(fxmlPath);
        shell.setTop(Navbar.create(fxmlPath, mapScreenWithTabs(fxmlPath), mapScreenWithEndBtn(fxmlPath)));
        shell.setCenter(content);
        scene.setRoot(shell);
    }

    // Screen without navbar
    public static void goToFullScreen(String fxmlPath) {
        scene.setRoot(load(fxmlPath));
    }


    private static Parent load(String fxmlPath) {
        try {
            return FXMLLoader.load(
                    Objects.requireNonNull(Router.class.getResource(fxmlPath)));
        } catch (Exception e) {
            throw new RuntimeException("Cannot load " + fxmlPath, e);
        }
    }

    private static boolean isOnboarding(String screen) {
        return screen.equals(Screens.ON_BOARDING)
                || screen.equals(Screens.ON_BOARDING2)
                || screen.equals(Screens.ON_BOARDING3);
    }

    private static Map<String, String> mapScreenWithTabs(String screen) {
        Map<String, String> tabs = new HashMap<>();
        if (isOnboarding(screen)) {
            tabs.put("Browse Jobs", Screens.BROWSE_JOBS);
        }

        else if (screen.equals(Screens.ADMIN_COMPANIES)||
                screen.equals(Screens.ADMIN_COMPANY_INFO) ||
                screen.equals(Screens.ADMIN_CREATE_COMPANY) ||
                screen.equals(Screens.ADMIN_EDIT_COMPANY) ||
                screen.equals(Screens.ADMIN_MESSAGES_INBOX) ||
                screen.equals(Screens.ADMIN_MESSAGES)
                )
        {
            tabs.put("Companies", Screens.ADMIN_COMPANIES);
            tabs.put("Users", Screens.ADMIN_USERS);
            tabs.put("Contact messages", Screens.ADMIN_MESSAGES_INBOX);
            //   tabs.getStyleClass().add();

        }

        return tabs;
    }

    private static Node mapScreenWithEndBtn(String screen) {
        if (isOnboarding(screen)) {
            Button skip = new Button("Skip");
            skip.getStyleClass().add("skip");
            skip.setOnAction(e -> goTo(Screens.CHOOSE_ACCOUNT));
            return skip;
        }
        if (screen.equals(Screens.CHOOSE_ACCOUNT)) {
            HBox box = new HBox(4);
            box.setAlignment(Pos.CENTER);

            Label question = new Label("Already have an account?");
            question.getStyleClass().add("signin-text");

            Button signIn = new Button("Sign in");
            signIn.getStyleClass().add("signin-link");
            signIn.setOnAction(e -> System.out.println("Sign in"));

            box.getChildren().addAll(question, signIn);
            return box;
        }

        if (screen.equals(Screens.ADMIN_COMPANIES) ||
                screen.equals(Screens.ADMIN_COMPANY_INFO)||
                screen.equals(Screens.ADMIN_CREATE_COMPANY)||
                screen.equals(Screens.ADMIN_EDIT_COMPANY) ||
                screen.equals(Screens.ADMIN_MESSAGES_INBOX) ||
                screen.equals(Screens.ADMIN_MESSAGES)
           )
        {
            HBox box = new HBox(4);
            box.setAlignment(Pos.CENTER);

            Label AdminBox = new Label("Admin");
            AdminBox.getStyleClass().add("chip");  // style in components.css for admin at top left of page


            box.getChildren().addAll(AdminBox);
            return box;
        }
        return null;
    }
}