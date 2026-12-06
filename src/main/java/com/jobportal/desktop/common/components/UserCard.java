package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.User;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

import java.util.function.Consumer;

public class UserCard extends ListCell<User> {

    private final GridPane row = new GridPane();
    private final Label name = new Label();
    private final Label email = new Label();
    private final Label role = new Label();
    private final Button view = new Button("View user");

    public UserCard(Consumer<User> onView) {
        applyColumns(row);
        row.setPadding(new Insets(0, 12, 0, 12));
        row.getRowConstraints().add(new RowConstraints());
        row.getRowConstraints().getFirst().setValignment(VPos.CENTER);
        row.setMinHeight(64);

        name.getStyleClass().add("cell-name");
        email.getStyleClass().add("cell-text");
        role.getStyleClass().add("role-text");
        view.getStyleClass().add("btn-outline");
        view.setOnAction(e -> {
            if (getItem() != null) onView.accept(getItem());
        });

        row.add(name, 0, 0);
        row.add(email, 1, 0);
        row.add(role, 2, 0);
        row.add(view, 3, 0);
        setGraphic(null);
    }

    /** Same widths for the header and every row. */
    public static void applyColumns(GridPane grid) {
        double[] widths = {28, 36, 20, 16};
        grid.getColumnConstraints().clear();
        for (double w : widths) {
            ColumnConstraints c = new ColumnConstraints();
            c.setPercentWidth(w);
            grid.getColumnConstraints().add(c);
        }
    }

    @Override
    protected void updateItem(User user, boolean empty) {
        super.updateItem(user, empty);
        if (empty || user == null) {
            setGraphic(null);
            return;
        }
        name.setText(user.getName());
        email.setText(user.getEmail());
        role.setText(user.getRole() == null ? "" : String.valueOf(user.getRole().getName()));
        setGraphic(row);
    }
}