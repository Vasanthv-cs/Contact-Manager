package com.vasanth.contactmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vasanth.contactmanager.model.Contact;
import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    // Search methods
    List<Contact> findByNameContainingIgnoreCase(String name);
    List<Contact> findByEmailContainingIgnoreCase(String email);
}
