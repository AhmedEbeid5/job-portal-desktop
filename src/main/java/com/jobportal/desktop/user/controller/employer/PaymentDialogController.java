package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.models.Payment;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;

public class PaymentDialogController {

    @FXML private Label subtitleLabel;
    @FXML private Label receiptIdLabel;
    @FXML private Label errorMessageLabel;
    @FXML private Label jobLabel;
    @FXML private Label methodLabel;
    @FXML private Label amountLabel;

    private boolean goToOverview;

    public void setPaymentData(Payment payment, String receiptId, String errorMessage) {
        String title = payment.getJob().getTitle();
        jobLabel.setText(title);
        methodLabel.setText(payment.getPaymentMethod());
        amountLabel.setText(payment.getCurrency() + " " + payment.getAmount());

        if (receiptId != null) { // completed dialog
            receiptIdLabel.setText(receiptId);
            subtitleLabel.setText("Featured payment for " + title + " succeeded.");
        }
        if (errorMessage != null) { // failed dialog
            errorMessageLabel.setText(errorMessage);
        }
    }

    public boolean shouldGoToOverview() {
        return goToOverview;
    }

    @FXML private void handleContinue(ActionEvent e)    { close(e, true); }
    @FXML private void handleTryAgain(ActionEvent e)    { close(e, false); }
    @FXML private void handleSaveRegular(ActionEvent e) { close(e, true); }

    private void close(ActionEvent e, boolean overview) {
        goToOverview = overview;
        ((Node) e.getSource()).getScene().getWindow().hide();
    }
}