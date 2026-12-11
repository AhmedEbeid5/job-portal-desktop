package com.jobportal.desktop.common.dialogs;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.config.ThemeConfig;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.function.Consumer;

public class DialogHelper {

    private DialogHelper(){

    }
    public static <T> T show(String fxmlPath, Consumer<T> setup) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Objects.requireNonNull(DialogHelper.class.getResource(fxmlPath)));
            Parent root = loader.load();
            T controller = loader.getController();
            if (setup != null) setup.accept(controller);

            Window owner = Router.getWindow();
            Scene ownerScene = owner.getScene();

            Scene scene = new Scene(root, ownerScene.getWidth(), ownerScene.getHeight());
            scene.setFill(Color.TRANSPARENT);
            ThemeConfig.apply(scene);

            Stage stage = new Stage(StageStyle.TRANSPARENT);
            stage.initOwner(owner);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            // cover the whole app window, so the overlay dims it
            stage.setX(owner.getX() + ownerScene.getX());
            stage.setY(owner.getY() + ownerScene.getY());
            stage.showAndWait();

            return controller;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
