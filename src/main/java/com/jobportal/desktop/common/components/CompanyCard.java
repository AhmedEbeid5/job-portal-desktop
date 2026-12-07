package com.jobportal.desktop.common.components;

import com.jobportal.desktop.models.Company;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.VBox;

public class CompanyCard extends ListCell<Company> {

    private final VBox card = new VBox(6);
    private final Label title = new Label();
    private final Label details = new Label();

    public CompanyCard() {
        card.getStyleClass().add("company-card");
        title.getStyleClass().add("cell-name");
        details.getStyleClass().add("preview-small");
        card.getChildren().addAll(title, details);
    }

    @Override
    protected void updateItem(Company company, boolean empty) {
        super.updateItem(company, empty);
        if (empty || company == null) {
            setGraphic(null);
            return;
        }
        refresh(company);
        setGraphic(card);
    }

    // the "· Selected" text must change when the selection changes
    @Override
    public void updateSelected(boolean selected) {
        super.updateSelected(selected);
        if (getItem() != null) refresh(getItem());
    }

    private void refresh(Company company) {
        title.setText(company.getName() + (isSelected() ? " · Selected" : ""));
        details.setText(describe(company));
    }
    private String describe(Company company) {
        StringBuilder text = new StringBuilder();
        if (company.getIndustry() != null) text.append(company.getIndustry());
        if (company.getLocations() != null) {
            if (!text.isEmpty()) text.append(" · ");
            text.append(company.getLocations());
        }
        return text.toString();
    }
}