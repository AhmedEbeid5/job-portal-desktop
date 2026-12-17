package com.jobportal.desktop.data;

import com.jobportal.desktop.models.Payment;
import java.util.List;

public interface PaymentDataSource {
    long nextId();
    void save(Payment payment);
    List<Payment> findAll();
}