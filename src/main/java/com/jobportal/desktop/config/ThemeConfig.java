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

    private static boolean fontsLoaded = false;

    public static void loadFonts() {
        String[] files = {
                "Poppins-Regular.ttf",
                "Poppins-Medium.ttf",
                "Poppins-SemiBold.ttf",
                "Poppins-Bold.ttf",
                "Inter-Bold.ttf",
                "Inter-Medium.ttf",
                "Inter-Regular.ttf",
                "Inter-SemiBold.ttf"
        };
        for (String f : files) {
            Font font = Font.loadFont(ThemeConfig.class.getResourceAsStream("/fonts/" + f), 14);
            System.out.println(f + " -> " + (font == null ? "FAILED" : font.getFamily()));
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