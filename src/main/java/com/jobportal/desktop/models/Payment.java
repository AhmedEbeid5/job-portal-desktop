package com.jobportal.desktop.models;

import java.math.BigDecimal;
import java.time.Instant;

public abstract class Payment extends BaseEntity implements Payable {
    private Long id;
    private User user;
    private Job job;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private Instant paidAt;

    public Payment() {
    }

    public Payment(Long id, User user, Job job, BigDecimal amount, String currency) {
        this.id = id;
        this.user = user;
        this.job = job;
        this.amount = amount;
        this.currency = currency;
        this.status = PaymentStatus.PENDING;
    }

    public abstract String getPaymentMethod();

    protected abstract boolean hasValidPaymentDetails();

    @Override
    public boolean processPayment() {
        if (!hasValidAmount() || !hasValidPaymentDetails()) {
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

    protected boolean hasValidAmount() {
        return amount != null && amount.compareTo(BigDecimal.ZERO) > 0;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public Instant getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(Instant paidAt) {
        this.paidAt = paidAt;
    }
}