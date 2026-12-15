package com.jobportal.desktop.models;

import java.math.BigDecimal;
import java.time.Instant;

public class CardPayment extends Payment {
    private String cardHolderName;
    private String lastFourDigits;

    public CardPayment() {
    }

    public CardPayment(Long id, User user, Job job, BigDecimal amount, String currency,
                       String cardHolderName, String lastFourDigits) {
        super(id, user, job, amount, currency);
        this.cardHolderName = cardHolderName;
        this.lastFourDigits = lastFourDigits;
    }

    @Override
    public String getPaymentMethod() {
        return "Card ending " + lastFourDigits;
    }

    @Override
    public boolean processPayment() {
        boolean validHolder = cardHolderName != null && !cardHolderName.isBlank();
        boolean validDigits = lastFourDigits != null && lastFourDigits.matches("\\d{4}");
        if (!hasValidAmount() || !validHolder || !validDigits) {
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

    public String getCardHolderName() {
        return cardHolderName;
    }

    public void setCardHolderName(String cardHolderName) {
        this.cardHolderName = cardHolderName;
    }

    public String getLastFourDigits() {
        return lastFourDigits;
    }

    public void setLastFourDigits(String lastFourDigits) {
        this.lastFourDigits = lastFourDigits;
    }
}