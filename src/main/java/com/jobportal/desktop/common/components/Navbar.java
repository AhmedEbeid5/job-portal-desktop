package com.jobportal.desktop.common.components;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.config.ThemeConfig;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class Navbar {
    private Navbar() {}

    public static HBox create(String activeTab, Map<String, String> tabs, Node end) {
        HBox bar = new HBox(20);
        bar.setAlignment(Pos.CENTER);
        bar.setMinHeight(60);
        bar.getStyleClass().addAll(ThemeConfig.NAVBAR);

        ImageView logo = new ImageView(new Image(Objects.requireNonNull(
                Navbar.class.getResource("/images/logo.png")).toExternalForm()));
        logo.setFitHeight(40);
        logo.setPreserveRatio(true);

        Region leftSpace = new Region();
        Region rightSpace = new Region();
        HBox.setHgrow(leftSpace, Priority.ALWAYS);
        HBox.setHgrow(rightSpace, Priority.ALWAYS);

        // same width as the logo, so the tabs stay centered
        Region balance = new Region();
        balance.setMinWidth(logo.getBoundsInLocal().getWidth());

        bar.getChildren().addAll(logo, leftSpace);
        if(tabs != null){
            tabs.forEach((label, screen) ->
                    bar.getChildren().add(makeTab(label, screen, activeTab, tabs)));
        }
        bar.getChildren().addAll(rightSpace, balance);

        if(end != null){
            bar.getChildren().add(end);
        }
        return bar;
    }

    private static Button makeTab(String label, String screen, String activeTab,
                                  Map<String, String> tabs) {
        Button tab = new Button(label);
        tab.getStyleClass().add(screen.equals(activeTab)
                ? ThemeConfig.NAV_TAB_ACTIVE
                : ThemeConfig.NAV_TAB);
        tab.setOnAction(e -> Router.goTo(screen));
        return tab;
    }


}