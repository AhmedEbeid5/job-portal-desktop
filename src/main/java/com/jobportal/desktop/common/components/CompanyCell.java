package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.Company;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class CompanyCell extends ListCell<Company> {

    private final Consumer<Company> onView;

    public CompanyCell(Consumer<Company> onView) {
        this.onView = onView;
        setStyle("-fx-background-color:transparent; -fx-padding:0;"
                + "-fx-border-color:transparent transparent #e2e8f0 transparent; -fx-border-width:0 0 1 0;");
    }

    @Override
    protected void updateItem(Company c, boolean empty) {
        super.updateItem(c, empty);
        if (empty || c == null) {
            setGraphic(null);
            setText(null);
            return;
        }

        GridPane row = new GridPane();
        int[] widths = {30, 20, 13, 13, 10, 14};
        for (int w : widths) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(w);
            row.getColumnConstraints().add(cc);
        }

        // Company logo + name + locations
        Label name = new Label(c.getName());
        name.setStyle("-fx-font-weight:bold; -fx-text-fill:-fx-text;");
        Label loc = new Label(c.getLocations() == null ? "" : c.getLocations());
        loc.getStyleClass().add("muted-small");
        VBox textBox = new VBox(2, name, loc);
        HBox nameBox = new HBox(10, CompanyLogo.create(c, 40), textBox);
        nameBox.setAlignment(Pos.CENTER_LEFT);
        nameBox.setStyle("-fx-padding:12 14;");

        // Industry / size / rating
        Label industry = cell(c.getIndustry());
        String sizeText = c.getSize() != null ? c.getSize()
                : (c.getEmployees() != null ? String.valueOf(c.getEmployees()) : "??");
        Label size = cell(sizeText);
        Label rating = cell(c.getRating() == null ? "??" : c.getRating() + " / 5");

        // Active jobs (filter by status here if your Job model has one)
        int jobCount = c.getJobs() == null ? 0 : c.getJobs().size();
        Label jobs = cell(jobCount == 0 ? "0 active jobs" : String.valueOf(jobCount));

        // Action column
        HBox action = new HBox();
        action.setAlignment(Pos.CENTER_RIGHT);
        action.setStyle("-fx-padding:10 14;");
        if (jobCount >= 0) {  // Adding condition to equal zero to make btn apper in case job count =0 , helping us edit delete it
            Button view = new Button("View company");
            view.setStyle("-fx-background-color:white; -fx-border-color:#e2e8f0;"
                    + "-fx-border-radius:8; -fx-background-radius:8;"
                    + "-fx-text-fill:-fx-primary; -fx-font-weight:bold;"
                    + "-fx-padding:8 14; -fx-cursor:hand;");
            view.setOnAction(e -> onView.accept(c));
            action.getChildren().add(view);
        } else {
            Label none = new Label("No active jobs");
            none.getStyleClass().add("muted-small");
            action.getChildren().add(none);
        }

        row.add(nameBox, 0, 0);
        row.add(industry, 1, 0);
        row.add(size, 2, 0);
        row.add(jobs, 3, 0);
        row.add(rating, 4, 0);
        row.add(action, 5, 0);

        setGraphic(row);
        setText(null);
    }

    private Label cell(String text) {
        Label l = new Label(text == null ? "—" : text);
        l.setStyle("-fx-padding:16 14;");
        return l;
    }
}