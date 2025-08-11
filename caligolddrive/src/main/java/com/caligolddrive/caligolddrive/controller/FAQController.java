
// Fixed FAQController.java
package com.caligolddrive.caligolddrive.controller;

import com.caligolddrive.caligolddrive.entity.FAQ;
import com.caligolddrive.caligolddrive.service.FAQService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faqs") // Changed from "/api/faqs"
@Slf4j
public class FAQController {
    private final FAQService faqService;

    @Autowired
    public FAQController(FAQService faqService) {
        this.faqService = faqService;
    }

    @GetMapping
    public List<FAQ> getAllFAQs() {
        log.info("Fetching all FAQs");
        return faqService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FAQ> getFAQById(@PathVariable Long id) {
        log.info("Fetching FAQ with ID: {}", id);
        return faqService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public FAQ createFAQ(@RequestBody FAQ faq) {
        log.info("Creating new FAQ");
        return faqService.save(faq);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FAQ> updateFAQ(@PathVariable Long id, @RequestBody FAQ faq) {
        log.info("Updating FAQ with ID: {}", id);
        return faqService.findById(id)
                .map(existingFAQ -> {
                    faq.setId(id);
                    return ResponseEntity.ok(faqService.save(faq));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFAQ(@PathVariable Long id) {
        log.info("Deleting FAQ with ID: {}", id);
        if (faqService.findById(id).isPresent()) {
            faqService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}