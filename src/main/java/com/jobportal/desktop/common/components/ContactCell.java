package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.Contact;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.OverrunStyle;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.Duration;
import java.time.Instant;
import java.util.function.Consumer;

public class ContactCell extends ListCell<Contact> {

    private final Consumer<Contact> onView;

    public ContactCell(Consumer<Contact> onView) {
        this.onView = onView;
        setPrefWidth(0);   // stop the cell from growing to fit its content
        setStyle("-fx-background-color:transparent; -fx-padding:0;"
                + "-fx-border-color:transparent transparent #e2e8f0 transparent; -fx-border-width:0 0 1 0;");
    }

    @Override
    protected void updateItem(Contact c, boolean empty) {
        super.updateItem(c, empty);
        if (empty || c == null) {
            setGraphic(null);
            setText(null);
            return;
        }

        GridPane row = new GridPane();
        row.prefWidthProperty().bind(widthProperty().subtract(2)); // always exactly the list's width
        row.setMinWidth(0);

        int[] widths = {22, 18, 26, 16, 18};
        for (int w : widths) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(w);
            row.getColumnConstraints().add(cc);
        }

        Label name = oneLine(orDash(c.getName()));
        name.setStyle("-fx-font-weight:bold; -fx-text-fill:-fx-text;");
        Label email = oneLine(orDash(c.getEmail()));
        email.getStyleClass().add("muted-small");
        VBox sender = new VBox(2, name, email);
        sender.setStyle("-fx-padding:16 14;");
        sender.setAlignment(Pos.CENTER_LEFT);

        Button view = new Button("View message");
        view.setStyle("-fx-background-color:white; -fx-border-color:#e2e8f0;"
                + "-fx-border-radius:8; -fx-background-radius:8;"
                + "-fx-text-fill:-fx-primary; -fx-font-weight:bold;"
                + "-fx-padding:8 14; -fx-cursor:hand;");
        view.setOnAction(e -> onView.accept(c));
        HBox action = new HBox(view);
        action.setAlignment(Pos.CENTER_RIGHT);
        action.setStyle("-fx-padding:10 14;");

        row.add(sender, 0, 0);
        row.add(cell(c.getSubject()), 1, 0);
        row.add(cell(c.getMessage()), 2, 0);
        row.add(cell(timeAgo(c.getCreatedAt())), 3, 0);
        row.add(action, 4, 0);

        setGraphic(row);
        setText(null);
    }

    /** Single line, ellipsis when too long, never forces the column wider. */
    private static Label oneLine(String text) {
        Label l = new Label(text.replaceAll("\\s+", " ").trim()); // kills the newlines that made the row tall
        l.setWrapText(false);
        l.setTextOverrun(OverrunStyle.ELLIPSIS);
        l.setMinWidth(0);
        l.setMaxWidth(Double.MAX_VALUE);
        return l;
    }

    private Label cell(String text) {
        Label l = new Label(orDash(text));
        l.setStyle("-fx-padding:16 14;");
        return l;
    }

    private static String orDash(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }

    public static String timeAgo(Instant t) {
        if (t == null) return "—";
        long mins = Duration.between(t, Instant.now()).toMinutes();
        if (mins < 1)  return "just now";
        if (mins < 60) return mins + "m ago";
        long hrs = mins / 60;
        if (hrs < 24)  return hrs + "h ago";
        return (hrs / 24) + "d ago";
    }
}