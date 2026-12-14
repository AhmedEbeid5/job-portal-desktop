package com.jobportal.desktop.models;

public interface Payable {
    boolean processPayment();

    String getReceiptSummary();
}