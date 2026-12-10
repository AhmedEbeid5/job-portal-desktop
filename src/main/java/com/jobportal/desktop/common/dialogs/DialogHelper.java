package com.jobportal.desktop.common.dialogs;

import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.config.ThemeConfig;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.effect.Effect;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Shows a Member 3 seeker dialog (e.g. {@code dialog/profile-updated.fxml})
 * over the current window.
 *
 * <p>The dialog is modal (the main UI cannot be used until it is closed),
 * dims the app with a translucent backdrop and blurs the app behind it,
 * matching the Figma dialog frames.</p>
 */
public class DialogHelper {

    /** Figma dialogs blur the workspace behind a #0a1429 backdrop. */
    private static final double BACKDROP_BLUR = 6.0;

    private DialogHelper() {
    }

    public static <T> T show(String fxmlPath, Consumer<T> setup) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Objects.requireNonNull(DialogHelper.class.getResource(fxmlPath)));
            Parent card = loader.load();
            T controller = loader.getController();
            if (setup != null) setup.accept(controller);

            Window owner = Router.getWindow();
            if (owner == null) {
                throw new IllegalStateException("Cannot show a dialog before the main window exists");
            }
            Scene ownerScene = owner.getScene();
            Parent ownerRoot = ownerScene.getRoot();
            Effect previousEffect = ownerRoot.getEffect();
            ownerRoot.setEffect(new GaussianBlur(BACKDROP_BLUR));

            // Full-window backdrop; the dialog card is centred on top of it.
            StackPane backdrop = new StackPane(card);
            backdrop.getStyleClass().add("m3-dialog-backdrop");
            backdrop.setPadding(new Insets(24));

            Scene scene = new Scene(backdrop, ownerScene.getWidth(), ownerScene.getHeight());
            scene.setFill(Color.TRANSPARENT);
            ThemeConfig.apply(scene);

            Stage stage = new Stage(StageStyle.TRANSPARENT);
            stage.initOwner(owner);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            // cover the whole app window, so the overlay dims it
            stage.setX(owner.getX() + ownerScene.getX());
            stage.setY(owner.getY() + ownerScene.getY());

            try {
                stage.showAndWait();
            } finally {
                ownerRoot.setEffect(previousEffect);
            }
            return controller;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
