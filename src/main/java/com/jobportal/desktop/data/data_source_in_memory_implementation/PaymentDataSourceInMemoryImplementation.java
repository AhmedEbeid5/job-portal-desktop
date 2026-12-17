package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.PaymentDataSource;
import com.jobportal.desktop.models.Payment;

import java.util.ArrayList;
import java.util.List;

public class PaymentDataSourceInMemoryImplementation implements PaymentDataSource {
    private final List<Payment> payments = new ArrayList<>();
    private long nextId = 104;

    @Override public long nextId() { return nextId++; }
    @Override public void save(Payment payment) { payments.add(payment); }
    @Override public List<Payment> findAll() { return new ArrayList<>(payments); }
}