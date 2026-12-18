package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.ContactDataSource;
import com.jobportal.desktop.models.Contact;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ContactDataSourceInMemoryImplementation implements ContactDataSource {
    private final List<Contact> contacts = new ArrayList<>();

    public ContactDataSourceInMemoryImplementation() {
        contacts.add(contact(1L, "Ahmed Ebeid", "jobseeker", "Question about job alerts", "Can you explain how job alerts are delivered?", "PENDING", "2026-02-01T09:00:00Z", "ahmed.ebeid@example.com"));
        contacts.add(contact(2L, "Sarah Chen", "employer", "Employer account setup", "How do I assign my team to a company profile?", "NEW", "2026-02-03T11:30:00Z", "sarah.chen@techcorp.com"));
        contacts.add(contact(3L, "Mona Hassan", "jobseeker", "Profile review", "Could you review my portfolio link?", "PENDING", "2026-02-05T15:45:00Z", "mona.hassan@example.com"));
        contacts.add(contact(4L, "David Kim", "employer", "Billing question", "Where can I find the invoice history?", "CLOSED", "2026-01-28T12:10:00Z", "david.kim@figma.com"));
        contacts.add(contact(5L, "Laila Mostafa", "Other", "Partnership request", "We would like to discuss a partnership opportunity.", "NEW", "2026-02-07T08:20:00Z", "laila@example.com"));
    }

    @Override
    public List<Contact> findAll() {
        return new ArrayList<>(contacts);
    }

    @Override
    public List<Contact> findByStatus(String status) {
        List<Contact> result = new ArrayList<>();
        for (Contact contact : contacts) {

            if (status.equalsIgnoreCase(contact.getStatus())) {
                System.out.println(contact.getName() + " - " + contact.getStatus());
                result.add(contact);
            }
        }
        return result;
    }

    @Override
    public List<Contact> findPending() {
        return findByStatus("PENDING");
    }

    @Override
    public List<Contact> findNew() {
        return findByStatus("NEW");
    }

    @Override
    public Optional<Contact> findById(Long id) {
        for (Contact contact : contacts) {
            if (contact.getId().equals(id)) {
                return Optional.of(contact);
            }
        }
        return Optional.empty();
    }



    @Override
    public Contact save(Contact contact) {
        contact.setId(contacts.isEmpty() ? 1L : contacts.getLast().getId() + 1);
        contacts.add(contact);
        return contact;
    }

    @Override
    public Optional<Contact> updateStatus(Long id, String status) {
        Optional<Contact> result = findById(id);
        result.ifPresent(contact -> contact.setStatus(status));
        System.out.println(result.get().getStatus());
        return result;
    }

    private Contact contact(long id, String name, String userType, String subject, String message, String status, String createdAt, String email) {
        Contact contact = new Contact();
        contact.setId(id);
        contact.setName(name);
        contact.setUserType(userType);
        contact.setSubject(subject);
        contact.setMessage(message);
        contact.setStatus(status);
        contact.setEmail(email);
        contact.setCreatedAt(Instant.parse(createdAt));
        contact.setCreatedBy("SYSTEM");
        return contact;
    }

}
