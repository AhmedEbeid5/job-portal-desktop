package com.jobportal.desktop.auth.controller;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.config.ThemeConfig;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

public class OnBoardingController {

    private static final String[] PAGES = {
            Screens.ON_BOARDING1,
            Screens.ON_BOARDING2,
            Screens.ON_BOARDING3
    };

    @FXML private StackPane body;
    @FXML private HBox dots;
    @FXML private Button nextButton;
    private int page = 0;   // no longer static

    @FXML
    private void initialize() {
        nextButton.setOnAction(e -> handleNext());
        showPage();
    }

    private void handleNext() {
        if (page < PAGES.length - 1) {
            page++;
            showPage();
        } else {
            Router.goTo(Screens.CHOOSE_ACCOUNT);
        }
    }

    private void showPage() {
        try {
            Node content = FXMLLoader.load(
                    Objects.requireNonNull(getClass().getResource(PAGES[page])));
            body.getChildren().setAll(content);
            animateIn(content);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        updateDots();
        nextButton.setText(page == PAGES.length - 1 ? "Get started  →" : "Next  →");
    }

    private void updateDots() {
        dots.getChildren().clear();
        for (int i = 0; i < PAGES.length; i++) {
            Region dot = new Region();
            dot.getStyleClass().add(ThemeConfig.DOT);
            if (i == page) dot.getStyleClass().add(ThemeConfig.DOT_ACTIVE);
            dots.getChildren().add(dot);
        }
    }

    private void animateIn(Node node) {
        FadeTransition fade = new FadeTransition(Duration.millis(350), node);
        fade.setFromValue(0);
        fade.setToValue(1);

        TranslateTransition slide = new TranslateTransition(Duration.millis(350), node);
        slide.setFromX(40);
        slide.setToX(0);

        new ParallelTransition(fade, slide).play();
    }
}