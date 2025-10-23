package com.vasanth.contactmanager.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.vasanth.contactmanager.model.Contact;
import com.vasanth.contactmanager.service.ContactService;

@CrossOrigin(origins = "http://localhost:3000")  // allow React frontend
@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService contactService;

    @Autowired
    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    // Get all contacts
    @GetMapping
    public ResponseEntity<List<Contact>> getAllContacts() {
        return ResponseEntity.ok(contactService.getAll());
    }

    // Create contact
    @PostMapping
    public ResponseEntity<Contact> createContact(@Valid @RequestBody Contact contact) {
        Contact saved = contactService.create(contact);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Get contact by ID
    @GetMapping("/{id}")
    public ResponseEntity<Contact> getContactById(@PathVariable Long id) {
        Contact contact = contactService.getById(id);
        return ResponseEntity.ok(contact);
    }

    // Update contact
    @PutMapping("/{id}")
    public ResponseEntity<Contact> updateContact(@PathVariable Long id, @Valid @RequestBody Contact updatedContact) {
        Contact updated = contactService.update(id, updatedContact);
        return ResponseEntity.ok(updated);
    }

    // Delete contact
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(@PathVariable Long id) {
        contactService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Search
    @GetMapping("/search")
    public ResponseEntity<List<Contact>> searchContacts(@RequestParam(required = false) String name,
                                                        @RequestParam(required = false) String email) {
        if (name != null && !name.isEmpty()) {
            return ResponseEntity.ok(contactService.searchByName(name));
        } else if (email != null && !email.isEmpty()) {
            return ResponseEntity.ok(contactService.searchByEmail(email));
        } else {
            return ResponseEntity.ok(contactService.getAll());
        }
    }

    // Pagination
    @GetMapping("/page")
    public ResponseEntity<Map<String, Object>> getContactsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Page<Contact> contacts = contactService.getPaged(page, size, sortBy, direction);

        Map<String, Object> response = new HashMap<>();
        response.put("contacts", contacts.getContent());
        response.put("currentPage", contacts.getNumber());
        response.put("totalItems", contacts.getTotalElements());
        response.put("totalPages", contacts.getTotalPages());

        return ResponseEntity.ok(response);
    }
}
