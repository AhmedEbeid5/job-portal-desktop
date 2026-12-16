package com.jobportal.desktop.models;

import java.math.BigDecimal;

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
    protected boolean hasValidPaymentDetails() {
        boolean validHolder = cardHolderName != null && !cardHolderName.isBlank();
        boolean validDigits = lastFourDigits != null && lastFourDigits.matches("\\d{4}");
        return validHolder && validDigits;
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