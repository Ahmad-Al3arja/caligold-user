
// Fixed ContactSubmissionController.java
package com.caligolddrive.caligolddrive.controller;

import com.caligolddrive.caligolddrive.entity.ContactSubmission;
import com.caligolddrive.caligolddrive.service.ContactSubmissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contact-submissions") // Changed from "/api/contact-submissions"
@Slf4j
public class ContactSubmissionController {
    private final ContactSubmissionService contactSubmissionService;

    @Autowired
    public ContactSubmissionController(ContactSubmissionService contactSubmissionService) {
        this.contactSubmissionService = contactSubmissionService;
    }

    @GetMapping
    public List<ContactSubmission> getAllContactSubmissions() {
        log.info("Fetching all contact submissions");
        return contactSubmissionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactSubmission> getContactSubmissionById(@PathVariable Long id) {
        log.info("Fetching contact submission with ID: {}", id);
        return contactSubmissionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ContactSubmission createContactSubmission(@RequestBody ContactSubmission contactSubmission) {
        log.info("Creating new contact submission");
        return contactSubmissionService.save(contactSubmission);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactSubmission> updateContactSubmission(@PathVariable Long id, @RequestBody ContactSubmission contactSubmission) {
        log.info("Updating contact submission with ID: {}", id);
        return contactSubmissionService.findById(id)
                .map(existingContactSubmission -> {
                    contactSubmission.setId(id);
                    return ResponseEntity.ok(contactSubmissionService.save(contactSubmission));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContactSubmission(@PathVariable Long id) {
        log.info("Deleting contact submission with ID: {}", id);
        if (contactSubmissionService.findById(id).isPresent()) {
            contactSubmissionService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}