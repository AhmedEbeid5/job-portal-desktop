package com.jobportal.desktop.data;

import com.jobportal.desktop.models.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactDataSource {
    List<Contact> findAll();

    List<Contact> findByStatus(String status);

    List<Contact> findPending();

    List<Contact> findNew();

    Optional<Contact> findById(Long id);

    Contact save(Contact contact);

    Optional<Contact> updateStatus(Long id, String status);
}
