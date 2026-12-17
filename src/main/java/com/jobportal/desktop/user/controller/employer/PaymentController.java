package com.jobportal.desktop.user.controller.employer;

import com.jobportal.desktop.common.dialogs.DialogHelper;
import com.jobportal.desktop.common.navigation.Router;
import com.jobportal.desktop.common.navigation.Screens;
import com.jobportal.desktop.models.*;
import com.jobportal.desktop.user.repository.EmployerRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

import java.math.BigDecimal;

public class PaymentController {

    private static final BigDecimal FEATURED_FEE = new BigDecimal("49.00");
    private static final String CURRENCY = "USD";

    @FXML private Label subtitleLabel;
    @FXML private RadioButton cardRadio;
    @FXML private HBox cardFieldsBox;
    @FXML private TextField cardholderField;
    @FXML private TextField lastFourField;
    @FXML private HBox walletFieldsBox;
    @FXML private ComboBox<String> walletProviderCombo;
    @FXML private TextField walletNumberField;
    @FXML private Label jobTitleLabel;
    @FXML private Label jobMetaLabel;

    private final EmployerRepository repository;
    private Job targetJob;

    public PaymentController(EmployerRepository repository) {
        this.repository = repository;
    }

    @FXML
    private void initialize() {
        targetJob = (Job) Router.getData();
        String company = repository.getCurrentCompany(currentUser())
                .map(Company::getName).orElse("your company");

        jobTitleLabel.setText(targetJob.getTitle());
        jobMetaLabel.setText(company + " · " + targetJob.getLocation() + " · " + targetJob.getWorkType());
        subtitleLabel.setText("Complete payment to publish " + targetJob.getTitle()
                + " as Featured for " + company + ".");
        handleMethodChange();
    }

    @FXML
    private void handleMethodChange() {
        boolean card = cardRadio.isSelected();
        cardFieldsBox.setVisible(card);
        cardFieldsBox.setManaged(card);
        walletFieldsBox.setVisible(!card);
        walletFieldsBox.setManaged(!card);
    }

    @FXML
    private void handleBack() {
        Job job = targetJob;
        Router.<CreateJobController>goTo(Screens.EMPLOYER_CREATE_JOB, c -> c.prefill(job));
    }

    @FXML
    private void handlePay() {
        long id = repository.nextPaymentId();
        Payment payment;
        String error;

        if (cardRadio.isSelected()) {
            String digits = lastFourField.getText().trim();
            payment = new CardPayment(id, currentUser(), targetJob, FEATURED_FEE, CURRENCY,
                    cardholderField.getText().trim(), digits.matches("\\d{4}") ? digits : "****");
            error = "Invalid card details or payment declined. Check details and try again.";
        } else {
            payment = new WalletPayment(id, currentUser(), targetJob, FEATURED_FEE, CURRENCY,
                    walletProviderCombo.getValue(), walletNumberField.getText().trim());
            error = "Invalid wallet details or payment declined. Check details and try again.";
        }

        boolean paid = payment.processPayment();
        repository.savePayment(payment);

        if (paid) {
            // save before the dialog, so closing it can't lead to paying twice
            Job saved = repository.saveDraft(currentUser(), targetJob);
            repository.updateJobStatus(currentUser(), saved.getId(), "ACTIVE");
            DialogHelper.<PaymentDialogController>show(Screens.PAYMENT_COMPLETED_DIALOG,
                    c -> c.setPaymentData(payment, "RCT-2026-" + id, null));
            Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, saved);
        } else {
            PaymentDialogController dialog = DialogHelper.show(Screens.PAYMENT_FAILED_DIALOG,
                    c -> c.setPaymentData(payment, null, error));
            if (dialog.shouldGoToOverview()) {
                targetJob.setFeatured(false);
                Job saved = repository.saveDraft(currentUser(), targetJob);
                Router.goTo(Screens.EMPLOYER_JOB_OVERVIEW, saved);
            }
        }
    }

    private User currentUser() {
        return Router.context().currentUser();
    }
}