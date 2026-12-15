package com.jobportal.desktop.common.components;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;

import java.io.ByteArrayInputStream;

/** Renders profile pictures as a square, centre-cropped photo clipped to a circle. */
public final class ProfilePhoto {
    private ProfilePhoto() {
    }

    /**
     * Shows {@code bytes} in {@code view} at the given square size. Missing or
     * unreadable data simply clears the image so the round frame stays visible.
     */
    public static void render(ImageView view, byte[] bytes, double size) {
        if (view == null) {
            return;
        }

        view.setFitWidth(size);
        view.setFitHeight(size);
        view.setPreserveRatio(true);
        view.setClip(new Circle(size / 2, size / 2, size / 2));

        if (bytes == null || bytes.length == 0) {
            view.setImage(null);
            view.setViewport(null);
            return;
        }

        try {
            Image image = new Image(new ByteArrayInputStream(bytes));
            if (image.isError() || image.getWidth() <= 0 || image.getHeight() <= 0) {
                view.setImage(null);
                view.setViewport(null);
                return;
            }

            // Centre-crop the source to a square so non-square photos still fill the circle.
            double side = Math.min(image.getWidth(), image.getHeight());
            view.setViewport(new Rectangle2D(
                    (image.getWidth() - side) / 2,
                    (image.getHeight() - side) / 2,
                    side,
                    side));
            view.setImage(image);
        } catch (RuntimeException ex) {
            view.setImage(null);
            view.setViewport(null);
        }
    }
}
