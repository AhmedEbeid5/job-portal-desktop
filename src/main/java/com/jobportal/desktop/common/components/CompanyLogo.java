package com.jobportal.desktop.common.components;

import com.jobportal.desktop.config.ThemeConfig;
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
        box.setStyle(ThemeConfig.COMPANY_LOGO_BOX + (size / 4) + ";");

        Label initials = new Label(initialsOf(c.getName()));
        initials.setStyle(ThemeConfig.COMPANY_LOGO_INITIALS_PREFIX + (size * 0.38) + "; -fx-text-fill:-fx-primary;");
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

                box.getChildren().add(iv);

                img.errorProperty().addListener((o, was, failed) -> {
                    if (failed) box.getChildren().remove(iv);   // fall back to initials
                });
                img.progressProperty().addListener((o, oldP, p) -> {
                    if (p.doubleValue() == 1.0 && !img.isError()) {
                        box.getChildren().remove(initials);
                    }
                });
                if (img.isError()) {
                    box.getChildren().remove(iv);
                } else if (img.getProgress() == 1.0) {
                    box.getChildren().remove(initials);
                }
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
