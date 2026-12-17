package com.jobportal.desktop.config;

import javafx.scene.Scene;
import javafx.scene.text.Font;

import java.util.Objects;

public final class ThemeConfig {
    private ThemeConfig() {}

    // Style class names, so nobody mistypes them
    public static final String BTN_PRIMARY   = "btn-primary";
    public static final String BTN_SECONDARY = "btn-secondary";
    public static final String BTN_DANGER    = "btn-danger";
    public static final String BADGE_ACTIVE  = "badge-active";
    public static final String CARD          = "card";
    public static final String DOT = "dot";
    public static final String DOT_ACTIVE = "dot-active";
    public static final String NAVBAR         = "navbar";
    public static final String NAV_TAB        = "nav-tab";
    public static final String NAV_TAB_ACTIVE = "nav-tab-active";

    public static final String STYLE_TRANSPARENT_LIST = "-fx-background-color: transparent; -fx-padding: 0 0 12 0;";
    public static final String STYLE_TRANSPARENT_LIST_COMPACT = "-fx-background-color: transparent; -fx-padding: 0 0 10 0;";
    public static final String STYLE_TRANSPARENT_LIST_TIGHT = "-fx-background-color: transparent; -fx-padding: 0 0 8 0;";
    public static final String STYLE_APPLICATION_CELL = "-fx-background-color:transparent; -fx-padding:0 0 20 0;";
    public static final String STYLE_ERROR_TEXT = "-fx-text-fill: #DC2626;";
    public static final String STYLE_SUCCESS_TEXT = "-fx-text-fill: #15803D;";
    public static final String STYLE_FILTER_ACTIVE = "-fx-background-color: #DBEAFE;";
    public static final String STYLE_FILTER_CLOSED = "-fx-background-color: #FEE2E2;";
    public static final String STYLE_FILTER_NONE = "";

    public static final String COMPANY_LOGO_BOX = "-fx-background-color:#eff6ff; -fx-background-radius:";
    public static final String COMPANY_LOGO_INITIALS_PREFIX = "-fx-font-weight:bold; -fx-font-size:";

    private static boolean fontsLoaded = false;

    public static void loadFonts() {
        String[] files = {
                "Inter-Regular.ttf",
                "Inter-Medium.ttf",
                "Inter-SemiBold.ttf",
                "Inter-Bold.ttf"
        };
        for (String f : files) {
            Font.loadFont(ThemeConfig.class.getResourceAsStream("/fonts/" + f), 14);
        }
    }

    public static void apply(Scene scene) {

        if (!fontsLoaded) {
            loadFonts();
            fontsLoaded = true;
        }
        scene.getStylesheets().addAll(
                res("/styles/theme.css"),        // root theme
                res("/styles/components.css"),   // buttons, inputs, badges, cards
                res("/styles/layouts.css")  ,      // navbar, page container
                res("/styles/nav-bar.css")
        );

    }

    private static String res(String path) {
        return Objects.requireNonNull(
                ThemeConfig.class.getResource(path),
                "CSS not found: " + path).toExternalForm();
    }
}