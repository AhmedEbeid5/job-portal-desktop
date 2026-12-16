package com.jobportal.desktop.contact.repository.impl;

import com.jobportal.desktop.data.ContactDataSource;
import com.jobportal.desktop.models.Contact;
import com.jobportal.desktop.contact.repository.ContactRepository;

import java.util.List;

public class InMemoryContactRepository implements ContactRepository {

    private final ContactDataSource contactDataSource;

    public InMemoryContactRepository(ContactDataSource contactDataSource) {
        this.contactDataSource = contactDataSource;
    }

    @Override
    public List<Contact> findPending() {
        return contactDataSource.findPending();
    }

    @Override
    public List<Contact> findAll() {
        return contactDataSource.findAll();
    }

    @Override
    public Contact send(Contact contact) {
        return contactDataSource.save(contact);
    }

    @Override
    public boolean close(Long id) {
        return contactDataSource.updateStatus(id, "CLOSED").isPresent();
    }


}