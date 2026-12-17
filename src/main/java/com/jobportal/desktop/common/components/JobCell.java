package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.Job;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class JobCell extends ListCell<Job> {

    private final Consumer<Job> onView;

    public JobCell(Consumer<Job> onView) {
        this.onView = onView;
        setStyle("-fx-background-color:transparent; -fx-padding:0;"
                + "-fx-border-color:transparent transparent #e2e8f0 transparent; -fx-border-width:0 0 1 0;");
    }

    // ====== EDIT THESE to match your Job model ======
    private static String title(Job j)    { return j.getTitle(); }
    private static String type(Job j)     { return j.getJobType(); }   // e.g. Full-time / Remote
    private static String location(Job j) { return j.getLocation(); }
    private static String salary(Job j) {
        if (j.getSalaryMin() == null || j.getSalaryMax() == null) return j.getSalaryCurrency();
        String cur = j.getSalaryCurrency() == null ? "EGP" : j.getSalaryCurrency();
        return String.format("%s %,d - %,d / %s", cur, j.getSalaryMin().intValue(), j.getSalaryMax().intValue(), j.getSalaryPeriod() == null ? "year" : j.getSalaryPeriod());
    }
    // =================================================

    @Override
    protected void updateItem(Job j, boolean empty) {
        super.updateItem(j, empty);
        if (empty || j == null) {
            setGraphic(null);
            setText(null);
            return;
        }

        GridPane row = new GridPane();
        int[] widths = {32, 16, 22, 14, 16};
        for (int w : widths) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(w);
            row.getColumnConstraints().add(cc);
        }

        Label title = new Label(orDash(title(j)));
        title.setStyle("-fx-font-weight:bold; -fx-text-fill:-fx-text;");
        VBox titleBox = new VBox(2, title);
        titleBox.setStyle("-fx-padding:16 14;");
        titleBox.setAlignment(Pos.CENTER_LEFT);

        Button view = new Button("View job");
        view.setStyle("-fx-background-color:white; -fx-border-color:#e2e8f0;"
                + "-fx-border-radius:8; -fx-background-radius:8;"
                + "-fx-text-fill:-fx-primary; -fx-font-weight:bold;"
                + "-fx-padding:8 14; -fx-cursor:hand;");
        view.setOnAction(e -> onView.accept(j));

        HBox action = new HBox(view);
        action.setAlignment(Pos.CENTER_RIGHT);
        action.setStyle("-fx-padding:10 14;");

        row.add(titleBox, 0, 0);
        row.add(cell(type(j)), 1, 0);
        row.add(cell(location(j)), 2, 0);
        row.add(cell(salary(j)), 3, 0);
        row.add(action, 4, 0);

        setGraphic(row);
        setText(null);
    }

    private Label cell(String text) {
        Label l = new Label(orDash(text));
        l.setStyle("-fx-padding:16 14;");
        return l;
    }

    private static String orDash(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }
}