package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.entity.ContactSubmission;
import com.caligolddrive.caligolddrive.repository.ContactSubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactSubmissionService {
    private final ContactSubmissionRepository contactSubmissionRepository;

    @Autowired
    public ContactSubmissionService(ContactSubmissionRepository contactSubmissionRepository) {
        this.contactSubmissionRepository = contactSubmissionRepository;
    }

    public List<ContactSubmission> findAll() {
        return contactSubmissionRepository.findAll();
    }

    public Optional<ContactSubmission> findById(Long id) {
        return contactSubmissionRepository.findById(id);
    }

    public ContactSubmission save(ContactSubmission contactSubmission) {
        return contactSubmissionRepository.save(contactSubmission);
    }

    public void deleteById(Long id) {
        contactSubmissionRepository.deleteById(id);
    }
} 