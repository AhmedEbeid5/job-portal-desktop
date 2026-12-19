package com.jobportal.desktop.common.components;

import com.jobportal.desktop.config.ThemeConfig;
import com.jobportal.desktop.models.Job;
import javafx.scene.control.ListCell;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class HomeJobCell extends ListCell<Job> {
    private final HomeJobCard card = new HomeJobCard();   // loaded once per cell
    private final Function<Job, Boolean> isSaved;
    private final Consumer<Job> onView;
    private final Consumer<Job> onSave;

    public HomeJobCell(Function<Job,Boolean> isSaved, Consumer<Job> onView, Consumer<Job> onSave) {
        this.isSaved = isSaved;
        this.onView = onView;
        this.onSave = onSave;
        setStyle(ThemeConfig.STYLE_TRANSPARENT_LIST);
        setPrefWidth(0);   // avoids a horizontal scrollbar
    }

    @Override
    protected void updateItem(Job job, boolean empty) {
        super.updateItem(job, empty);
        if (empty || job == null) {
            setGraphic(null);
            return;
        }
        card.setJob(job, isSaved.apply(job), () -> onSave.accept(job), () -> onView.accept(job));
        setGraphic(card);
    }
}