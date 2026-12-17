package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.CardPayment;
import com.jobportal.desktop.models.Job;
import com.jobportal.desktop.models.Payment;
import com.jobportal.desktop.models.PaymentStatus;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.models.WalletPayment;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.math.BigDecimal;

public class PaymentController {

    private static final BigDecimal FEATURED_FEE = new BigDecimal("1500.00");
    private static final String CURRENCY = "EGP";
    private static long nextPaymentId = 104L;

    @FXML private Label subtitleLabel;
    @FXML private ToggleGroup methodGroup;
    @FXML private RadioButton cardRadio;
    @FXML private RadioButton walletRadio;
    @FXML private VBox cardFieldsBox;
    @FXML private TextField cardholderField;
    @FXML private TextField cardNumberField;
    @FXML private TextField cardExpiryField;
    @FXML private TextField cardCvvField;
    @FXML private HBox walletFieldsBox;
    @FXML private ComboBox<String> walletProviderCombo;
    @FXML private TextField walletNumberField;
    @FXML private Label jobTitleLabel;
    @FXML private Label jobMetaLabel;

    private Job targetJob;

    @FXML
    private void initialize() {
        Object data = Router.getData();
        if (data instanceof Job job) {
            targetJob = job;
        } else {
            targetJob = new Job();
            targetJob.setTitle("Product designer · New role");
            targetJob.setLocation("Washington, DC");
            targetJob.setWorkType("Hybrid");
        }

        String title = targetJob.getTitle() != null ? targetJob.getTitle() : "New Job Listing";
        jobTitleLabel.setText(title);
        subtitleLabel.setText("Complete payment to publish " + title + " as Featured.");

        String location = targetJob.getLocation() != null ? targetJob.getLocation() : "Remote";
        String workType = targetJob.getWorkType() != null ? targetJob.getWorkType() : "Full-time";
        jobMetaLabel.setText(location + " · " + workType);

        handleMethodChange();
    }

    @FXML
    private void handleMethodChange() {
        boolean isCard = cardRadio.isSelected();
        cardFieldsBox.setVisible(isCard);
        cardFieldsBox.setManaged(isCard);
        walletFieldsBox.setVisible(!isCard);
        walletFieldsBox.setManaged(!isCard);
    }

    @FXML
    private void handleBack() {
        Router.goTo(Screens.EMPLOYER_CREATE_JOB);
    }

    @FXML
    private void handlePay() {
        User payer = Router.context().isSignedIn() ? Router.context().currentUser() : null;
        long paymentId = nextPaymentId++;

        Payment payment;
        boolean inputsValid;
        String errorMessage;

        if (cardRadio.isSelected()) {
            String holder = cardholderField.getText() != null ? cardholderField.getText().trim() : "";
            String digits = cardNumberField.getText() != null
                    ? cardNumberField.getText().replaceAll("[\\s-]", "")
                    : "";
            String expiry = cardExpiryField.getText() != null ? cardExpiryField.getText().trim() : "";
            String cvv = cardCvvField.getText() != null ? cardCvvField.getText().trim() : "";

            boolean validCardNumber = digits.matches("\\d{16}");
            boolean validExpiry = expiry.matches("(0[1-9]|1[0-2])/\\d{2}");
            boolean validCvv = cvv.matches("\\d{3,4}");
            inputsValid = !holder.isEmpty() && validCardNumber && validExpiry && validCvv;

            String lastFour = validCardNumber ? digits.substring(12) : "****";
            payment = new CardPayment(
                    paymentId,
                    payer,
                    targetJob,
                    FEATURED_FEE,
                    CURRENCY,
                    holder,
                    lastFour
            );
            errorMessage = "Invalid card details. Enter cardholder name, 16-digit card number, expiry (MM/YY), and CVV.";
        } else {
            String provider = walletProviderCombo.getValue() != null ? walletProviderCombo.getValue() : "";
            String number = walletNumberField.getText() != null ? walletNumberField.getText().trim() : "";
            inputsValid = !provider.isEmpty() && number.matches("\\d{10,15}");
            payment = new WalletPayment(
                    paymentId,
                    payer,
                    targetJob,
                    FEATURED_FEE,
                    CURRENCY,
                    provider,
                    number
            );
            errorMessage = "Invalid wallet details. Choose a wallet provider and enter a valid mobile number (11 digits).";
        }

        boolean success = inputsValid && payment.processPayment();
        if (!success) {
            payment.setStatus(PaymentStatus.FAILED);
        }

        if (success) {
            String receiptId = "RCT-2026-" + paymentId;
            PaymentDialogController dialog = DialogHelper.show(
                    Screens.PAYMENT_COMPLETED_DIALOG,
                    c -> c.setPaymentData(payment, receiptId, null)
            );
            if (dialog.shouldGoToOverview()) {
                Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, (Object) null);
            }
        } else {
            PaymentDialogController dialog = DialogHelper.show(
                    Screens.PAYMENT_FAILED_DIALOG,
                    c -> c.setPaymentData(payment, null, errorMessage)
            );
            if (dialog.shouldGoToOverview()) {
                targetJob.setFeatured(false);
                Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, (Object) null);
            }
        }
    }
}