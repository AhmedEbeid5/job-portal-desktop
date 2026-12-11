package com.jobportal.desktop.user.admin.controller;

import com.jobportal.desktop.common.components.CompanyCard;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.User;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.List;

public class AssignDialogController {

    @FXML private Label subtitleLabel;
    @FXML private ListView<Company> companyList;
    @FXML private Button assignButton;
    private Company selected;

    @FXML
    private void initialize() {
        companyList.setCellFactory(lv -> new CompanyCard());
        assignButton.disableProperty().bind(
                companyList.getSelectionModel().selectedItemProperty().isNull());
        companyList.setMaxHeight(3 * 84 + 2);
        companyList.prefHeightProperty().bind(
                Bindings.size(companyList.getItems()).multiply(84).add(2));
    }

    public void setUser(User user) {
        subtitleLabel.setText(user.getName() + " · " + user.getEmail());
    }

    public void setCompanies(List<Company> companies) {
        companyList.getItems().setAll(companies);
    }

    /** null if the dialog was cancelled */
    public Company getSelected() { return selected; }

    @FXML
    private void onAssign() {
        selected = companyList.getSelectionModel().getSelectedItem();
        close();
    }

    @FXML private void onCancel() { close(); }

    private void close() { subtitleLabel.getScene().getWindow().hide(); }
}