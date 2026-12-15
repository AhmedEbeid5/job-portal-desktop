package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.models.Payment;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PaymentDialogController {

    @FXML private Label subtitleLabel;
    @FXML private Label receiptIdLabel;
    @FXML private Label errorMessageLabel;
    @FXML private Label jobLabel;
    @FXML private Label methodLabel;
    @FXML private Label amountLabel;
    @FXML private Button continueButton;
    @FXML private Button tryAgainButton;
    @FXML private Button saveRegularButton;

    private boolean shouldGoToOverview = false;

    public void setPaymentData(Payment payment, String receiptId, String errorMessage) {
        String jobTitle = (payment.getJob() != null && payment.getJob().getTitle() != null)
                ? payment.getJob().getTitle()
                : "Product designer · New role";

        if (jobLabel != null) {
            jobLabel.setText(jobTitle);
        }
        if (methodLabel != null) {
            methodLabel.setText(payment.getPaymentMethod());
        }
        if (amountLabel != null) {
            amountLabel.setText(payment.getCurrency() + " " + payment.getAmount());
        }
        if (receiptIdLabel != null && receiptId != null) {
            receiptIdLabel.setText(receiptId);
        }
        if (errorMessageLabel != null && errorMessage != null) {
            errorMessageLabel.setText(errorMessage);
        }
    }

    public boolean shouldGoToOverview() {
        return shouldGoToOverview;
    }

    @FXML
    private void handleContinue() {
        shouldGoToOverview = true;
        close(continueButton);
    }

    @FXML
    private void handleTryAgain() {
        shouldGoToOverview = false;
        close(tryAgainButton);
    }

    @FXML
    private void handleSaveRegular() {
        shouldGoToOverview = true;
        close(saveRegularButton);
    }

    private void close(Button source) {
        if (source != null && source.getScene() != null) {
            source.getScene().getWindow().hide();
        }
    }
}