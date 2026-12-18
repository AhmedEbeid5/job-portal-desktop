package com.jobportal.desktop.contact.repository;

import com.jobportal.desktop.models.Contact;

import java.util.List;

public interface ContactRepository {
    List<Contact> findPending();
    List<Contact> findAll();
    Contact send(Contact contact);
    boolean close(String username, Long id);
}