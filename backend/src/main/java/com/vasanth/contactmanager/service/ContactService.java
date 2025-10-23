package com.vasanth.contactmanager.service;

import com.vasanth.contactmanager.model.Contact;
import com.vasanth.contactmanager.repository.ContactRepository;
import com.vasanth.contactmanager.exception.ContactNotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository repo;

    public ContactService(ContactRepository repo) {
        this.repo = repo;
    }

    public List<Contact> getAll() {
        return repo.findAll();
    }

    public Contact create(Contact contact) {
        return repo.save(contact);
    }

    public Contact getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ContactNotFoundException(id));
    }

    public Contact update(Long id, Contact updatedContact) {
        return repo.findById(id)
                .map(c -> {
                    c.setName(updatedContact.getName());
                    c.setEmail(updatedContact.getEmail());
                    c.setPhone(updatedContact.getPhone());
                    return repo.save(c);
                })
                .orElseThrow(() -> new ContactNotFoundException(id));
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ContactNotFoundException(id);
        repo.deleteById(id);
    }

    public List<Contact> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    public List<Contact> searchByEmail(String email) {
        return repo.findByEmailContainingIgnoreCase(email);
    }

    public Page<Contact> getPaged(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return repo.findAll(pageable);
    }
}
