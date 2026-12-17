package com.jobportal.desktop.common.components;

import com.jobportal.desktop.config.ThemeConfig;
import com.jobportal.desktop.models.Job;
import javafx.scene.control.ListCell;

import java.util.function.Consumer;
import java.util.function.Function;

public class DiscoverJobCardCell extends ListCell<Job> {
    private final DiscoverJobCard card = new DiscoverJobCard();   // loaded once per cell
    private final Function<Job, Boolean> isSaved;
    private final Consumer<Job> onView;
    private final Consumer<Job> onSave;

    public DiscoverJobCardCell(Function<Job, Boolean> isSaved, Consumer<Job> onView, Consumer<Job> onSave) {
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
        card.setJob(job, isSaved.apply(job), () -> onView.accept(job), () -> onSave.accept(job));
        setGraphic(card);
    }
}
