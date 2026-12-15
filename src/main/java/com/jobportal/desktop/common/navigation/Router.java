package com.jobportal.desktop.common.navigation;

import com.jobportal.desktop.common.components.Navbar;
import com.jobportal.desktop.config.AppContext;
import com.jobportal.desktop.config.ControllerFactory;
import com.jobportal.desktop.config.ThemeConfig;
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
import javafx.stage.Window;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

public final class Router {
    private static Scene scene;
    private static Object navigationData;
    private static final BorderPane shell = new BorderPane();
    private static AppContext ctx;

    private Router() {}

    public static void init(Stage stage, AppContext context) {
        ctx = context;
        scene = new Scene(shell, 1280, 700);   // starting size only
        stage.setMinWidth(700);
        stage.setMinHeight(700);
        ThemeConfig.apply(scene);
        stage.setScene(scene);
        stage.show();
    }

    public static AppContext context() {
        return Objects.requireNonNull(ctx, "Router.init() was not called");
    }

    public static void start() {
        goTo(Screens.ADMIN_COMPANIES);
    }

    // Screen with navbar
    public static void goTo(String fxmlPath) {
        Parent content = load(fxmlPath);
        shell.setTop(Navbar.create(fxmlPath, mapScreenWithTabs(fxmlPath), mapScreenWithEndBtn(fxmlPath)));
        shell.setCenter(content);
        scene.setRoot(shell);
    }

    public static <T> void goTo(String fxmlPath, Consumer<T> init) {
        FXMLLoader loader = loader(fxmlPath);

        Parent content;
        try {
            content = loader.load();
        } catch (IOException e) {
            throw new RuntimeException("Cannot load " + fxmlPath, e);
        }
        init.accept(loader.getController());

        shell.setTop(Navbar.create(fxmlPath, mapScreenWithTabs(fxmlPath), mapScreenWithEndBtn(fxmlPath)));
        shell.setCenter(content);
        scene.setRoot(shell);
    }

    private static FXMLLoader loader(String fxmlPath) {
        FXMLLoader loader = new FXMLLoader(
                Objects.requireNonNull(Router.class.getResource(fxmlPath)));
        loader.setControllerFactory(type -> ControllerFactory.create(fxmlPath, type, context()));
        return loader;
    }

    public static void goTo(String fxmlPath, Object data) {
        navigationData = data;                       // must be set BEFORE load(), initialize() reads it
        goTo(fxmlPath);
    }
    public static Object getData() {
        return navigationData;
    }
    // Screen without navbar
    public static void goToFullScreen(String fxmlPath) {
        scene.setRoot(load(fxmlPath));
    }


    private static Parent load(String fxmlPath) {
        try {
            return loader(fxmlPath).load();
        } catch (IOException e) {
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
        }else if (screen.equals(Screens.ADMIN_COMPANIES) ||
                screen.equals(Screens.ADMIN_COMPANY_INFO)||
                screen.equals(Screens.ADMIN_CREATE_COMPANY)||
                screen.equals(Screens.ADMIN_EDIT_COMPANY) ||
                screen.equals(Screens.ADMIN_MESSAGES_INBOX) ||
                screen.equals(Screens.ADMIN_MESSAGES) ||
                screen.equals(Screens.ADMIN_FIND_USER)
        )
        {
            tabs.put("Companies", Screens.ADMIN_COMPANIES);
            tabs.put("Users", Screens.ADMIN_FIND_USER);
            tabs.put("Contact messages", Screens.ADMIN_MESSAGES);
            //   tabs.getStyleClass().add();

        }else if (screen.equals(Screens.SEEKER_CONTACT) ||
                screen.equals(Screens.SEEKER_PROFILE)||
                screen.equals(Screens.SEEKER_PROFILE_EDIT)||
                screen.equals(Screens.MY_APPLICATIONS) ||
                screen.equals(Screens.SEEKER_SAVED) ||
                screen.equals(Screens.APPLICATION_DETAILS)
        )
        {
            tabs.put("Discover", Screens.SEEKER_PROFILE_EDIT);
            tabs.put("Saved", Screens.SEEKER_SAVED);
            tabs.put("Applications", Screens.MY_APPLICATIONS);
            tabs.put("Profile", Screens.SEEKER_PROFILE);
            tabs.put("Contact", Screens.SEEKER_CONTACT);
            //   tabs.getStyleClass().add();
        }else if (screen.equals(Screens.EMPLOYER_ACCESS) ||
                screen.equals(Screens.EMPLOYER_CREATE_JOB) ||
                screen.equals(Screens.EMPLOYER_DASHBOARD) ||
                screen.equals(Screens.EMPLOYER_JOB_OVERVIEW) ||
                screen.equals(Screens.EMPLOYER_JOB_APPLICANTS) ||
                screen.equals(Screens.EMPLOYER_CONTACT) ||
                screen.equals(Screens.UPDATE_STATUS) ||
                screen.equals(Screens.NOTES_STATUS) ||
                screen.equals(Screens.EMPLOYER_VIEW_APPLICANT) ||
                screen.equals(Screens.EMPLOYER_PAYMENT)
        )
        {
            tabs.put("Company jobs", Screens.EMPLOYER_DASHBOARD);
            tabs.put("Create job", Screens.EMPLOYER_CREATE_JOB);
            tabs.put("Contact", Screens.EMPLOYER_CONTACT);
        }

        return tabs;
    }

    private static Node mapScreenWithEndBtn(String screen) {
        if (isOnboarding(screen)) {
            Button skip = new Button("Skip");
            skip.getStyleClass().add("skip");
            skip.setOnAction(e -> goTo(Screens.SIGN_IN));
            return skip;
        }
        if (screen.equals(Screens.CHOOSE_ACCOUNT)) {
            HBox box = new HBox(4);
            box.setAlignment(Pos.CENTER);

            Label question = new Label("Already have an account?");
            question.getStyleClass().add("signin-text");

            Button signIn = new Button("Sign in");
            signIn.getStyleClass().add("signin-link");
            signIn.setOnAction(e -> Router.goTo(Screens.SIGN_IN));

            box.getChildren().addAll(question, signIn);
            return box;
        }
        if(screen.equals(Screens.SIGN_IN) || screen.equals(Screens.SEEKER_SIGN_UP_STEP2)){
            HBox box = new HBox(4);
            box.setAlignment(Pos.CENTER);

            Label question = new Label("New?");
            question.getStyleClass().add("signin-text");

            Button signIn = new Button("Sign up");
            signIn.getStyleClass().add("signin-link");
            signIn.setOnAction(e -> Router.goTo(Screens.CHOOSE_ACCOUNT));

            box.getChildren().addAll(question, signIn);
            return box;
        }

        if (screen.equals(Screens.ADMIN_COMPANIES) ||
                screen.equals(Screens.ADMIN_COMPANY_INFO)||
                screen.equals(Screens.ADMIN_CREATE_COMPANY)||
                screen.equals(Screens.ADMIN_EDIT_COMPANY) ||
                screen.equals(Screens.ADMIN_MESSAGES_INBOX) ||
                screen.equals(Screens.ADMIN_MESSAGES) ||
                screen.equals(Screens.ADMIN_FIND_USER)

        )
        {
            Label admin = new Label("Admin");
            admin.getStyleClass().add("badge-admin");
            return admin;
        }else if (screen.equals(Screens.SEEKER_CONTACT) ||
                screen.equals(Screens.SEEKER_PROFILE)||
                screen.equals(Screens.SEEKER_PROFILE_EDIT)||
                screen.equals(Screens.MY_APPLICATIONS) ||
                screen.equals(Screens.SEEKER_SAVED) ||
                screen.equals(Screens.APPLICATION_DETAILS)
        )
        {
            Label job_seeker = new Label("Job Seeker");
            job_seeker.getStyleClass().add("badge-admin");
            return job_seeker;
        }
        if(screen.equals(Screens.EMPLOYER_ACCESS) ||
                screen.equals(Screens.EMPLOYER_CREATE_JOB) ||
                screen.equals(Screens.EMPLOYER_DASHBOARD) ||
                screen.equals(Screens.EMPLOYER_JOB_OVERVIEW) ||
                screen.equals(Screens.EMPLOYER_JOB_APPLICANTS) ||
                screen.equals(Screens.EMPLOYER_CONTACT) ||
                screen.equals(Screens.UPDATE_STATUS) ||
                screen.equals(Screens.NOTES_STATUS) ||
                screen.equals(Screens.EMPLOYER_VIEW_APPLICANT) ||
                screen.equals(Screens.EMPLOYER_PAYMENT)
        )
        {
            Label employer = new Label("Employer");
            employer.getStyleClass().add("badge-admin");
            return employer;
        }
        return null;
    }

    // import javafx.stage.Window;
    public static Window getWindow() {
        return scene.getWindow();
    }
}