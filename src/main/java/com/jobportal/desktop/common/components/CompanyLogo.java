package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.Company;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

public final class CompanyLogo {
    private CompanyLogo() {}

    public static Node create(Company c, double size) {
        StackPane box = new StackPane();
        box.setMinSize(size, size);
        box.setPrefSize(size, size);
        box.setMaxSize(size, size);
        box.setStyle("-fx-background-color:#eff6ff; -fx-background-radius:" + (size / 4) + ";");

        Label initials = new Label(initialsOf(c.getName()));
        initials.setStyle("-fx-font-weight:bold; -fx-font-size:" + (size * 0.38) + "; -fx-text-fill:-fx-primary;");
        box.getChildren().add(initials);

        String logo = c.getLogo();
        if (logo != null && !logo.isBlank()) {
            try {
                Image img = new Image(logo, size, size, true, true, true); // loads in background
                ImageView iv = new ImageView(img);
                iv.setFitWidth(size);
                iv.setFitHeight(size);
                iv.setPreserveRatio(true);

                Rectangle clip = new Rectangle(size, size);
                clip.setArcWidth(size / 2);
                clip.setArcHeight(size / 2);
                iv.setClip(clip);

                img.errorProperty().addListener((o, was, failed) -> {
                    if (failed) box.getChildren().remove(iv);   // fall back to initials
                });
                box.getChildren().add(iv);
            } catch (IllegalArgumentException ignored) {
                // invalid URL -> initials only
            }
        }
        return box;
    }

    private static String initialsOf(String name) {
        if (name == null || name.isBlank()) return "?";
        String[] parts = name.trim().split("\\s+");
        String s = parts[0].substring(0, 1);
        if (parts.length > 1) s += parts[1].substring(0, 1);
        return s.toUpperCase();
    }
}
