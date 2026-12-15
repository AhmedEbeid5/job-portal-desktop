package com.jobportal.desktop.models;

import java.math.BigDecimal;
import java.time.Instant;

public class WalletPayment extends Payment {
    private String walletProvider;
    private String walletNumber;

    public WalletPayment() {
    }

    public WalletPayment(Long id, User user, Job job, BigDecimal amount, String currency,
                         String walletProvider, String walletNumber) {
        super(id, user, job, amount, currency);
        this.walletProvider = walletProvider;
        this.walletNumber = walletNumber;
    }

    @Override
    public String getPaymentMethod() {
        return walletProvider + " (" + walletNumber + ")";
    }

    @Override
    public boolean processPayment() {
        boolean validProvider = walletProvider != null && !walletProvider.isBlank();
        boolean validNumber = walletNumber != null && walletNumber.matches("\\d{10,15}");
        if (!hasValidAmount() || !validProvider || !validNumber) {
            setStatus(PaymentStatus.FAILED);
            return false;
        }
        setStatus(PaymentStatus.COMPLETED);
        setPaidAt(Instant.now());
        if (getJob() != null) {
            getJob().setFeatured(true);
        }
        return true;
    }

    @Override
    public String getReceiptSummary() {
        String jobTitle = getJob() != null ? getJob().getTitle() : "Featured Job";
        return jobTitle + " | " + getPaymentMethod()
                + " | " + getCurrency() + " " + getAmount()
                + " | Status: " + getStatus();
    }

    public String getWalletProvider() {
        return walletProvider;
    }

    public void setWalletProvider(String walletProvider) {
        this.walletProvider = walletProvider;
    }

    public String getWalletNumber() {
        return walletNumber;
    }

    public void setWalletNumber(String walletNumber) {
        this.walletNumber = walletNumber;
    }
}