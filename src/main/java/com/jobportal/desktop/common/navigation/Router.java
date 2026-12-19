package com.jobportal.desktop.common.navigation;

import com.jobportal.desktop.common.components.Navbar;
import com.jobportal.desktop.config.AppContext;
import com.jobportal.desktop.config.ControllerFactory;
import com.jobportal.desktop.config.ThemeConfig;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;

public final class Router {
    private static Scene scene;
    private static Object navigationData;
    private static final BorderPane shell = new BorderPane();
    private static final Set<String> EMPLOYER_SCREENS = Set.of(
            Screens.EMPLOYER_ACCESS,
            Screens.EMPLOYER_CREATE_JOB,
            Screens.EMPLOYER_DASHBOARD,
            Screens.EMPLOYER_JOB_OVERVIEW,
            Screens.EMPLOYER_JOB_APPLICANTS,
            Screens.EMPLOYER_CONTACT,
            Screens.UPDATE_STATUS,
            Screens.NOTES_STATUS,
            Screens.EMPLOYER_VIEW_APPLICANT,
            Screens.EMPLOYER_PAYMENT
    );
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
        goTo(Screens.ON_BOARDING);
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
        loader.setControllerFactory(type -> ControllerFactory.create(type, context()));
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

    private static boolean isEmployerScreen(String screen) {
        return EMPLOYER_SCREENS.contains(screen);
    }

    private static Map<String, String> mapScreenWithTabs(String screen) {
        Map<String, String> tabs = new HashMap<>();
        if (screen.equals(Screens.ADMIN_COMPANIES) ||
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
                screen.equals(Screens.APPLICATION_DETAILS) ||
                screen.equals(Screens.SEEKER_HOME) ||
                screen.equals(Screens.FIND_JOBS) ||
                screen.equals(Screens.JOB_DETAILS)
        )
        {
            tabs.put("Discover", Screens.FIND_JOBS);
            tabs.put("Saved", Screens.SEEKER_SAVED);
            tabs.put("Applications", Screens.MY_APPLICATIONS);
            tabs.put("Profile", Screens.SEEKER_PROFILE);
            tabs.put("Contact", Screens.SEEKER_CONTACT);
            //   tabs.getStyleClass().add();
        }else if (screen.equals(Screens.EMPLOYER_ACCESS)) {
            // no tabs, only end button
        }else if (isEmployerScreen(screen))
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
            return userMenu("Admin");
        }else if (screen.equals(Screens.SEEKER_CONTACT) ||
                screen.equals(Screens.SEEKER_PROFILE)||
                screen.equals(Screens.SEEKER_PROFILE_EDIT)||
                screen.equals(Screens.MY_APPLICATIONS) ||
                screen.equals(Screens.SEEKER_SAVED) ||
                screen.equals(Screens.APPLICATION_DETAILS) ||
                screen.equals(Screens.SEEKER_HOME) ||
                screen.equals(Screens.FIND_JOBS) ||
                screen.equals(Screens.JOB_DETAILS)
        )
        {
            return userMenu("Job Seeker");
        }
        if (isEmployerScreen(screen))
        {
            return userMenu("Employer");
        }
        return null;
    }

    private static Node userMenu(String labelText) {
        Label label = new Label(labelText + "  ▾");
        label.getStyleClass().addAll("badge-admin", "user-menu");
        ContextMenu menu = new ContextMenu();
        menu.getStyleClass().add("user-menu-popup");
        MenuItem logout = new MenuItem("Logout");
        logout.getStyleClass().add("user-menu-logout");
        logout.setOnAction(e -> {
            context().signOut();
            goTo(Screens.SIGN_IN);
        });
        menu.getItems().add(logout);
        label.setOnMouseClicked(e -> {
            if (menu.isShowing()) {
                menu.hide();
            } else {
                menu.show(label, Side.BOTTOM, 0, 6);
            }
        });
        return label;
    }

    public static Window getWindow() {
        return scene.getWindow();
    }
}