package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.entity.FAQ;
import com.caligolddrive.caligolddrive.service.FAQService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/faqs")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin FAQ Management", description = "Admin FAQ management operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminFAQController {
    
    private final FAQService faqService;
    
    @GetMapping
    @Operation(summary = "Get all FAQs (admin)")
    public ResponseEntity<Page<FAQ>> getAllFAQs(Pageable pageable) {
        try {
            log.info("Admin fetching all FAQs");
            Page<FAQ> faqs = faqService.getAllFAQs(pageable);
            return ResponseEntity.ok(faqs);
        } catch (Exception e) {
            log.error("Error fetching FAQs for admin", e);
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get FAQ by ID (admin)")
    public ResponseEntity<FAQ> getFAQById(@PathVariable Long id) {
        try {
            log.info("Admin fetching FAQ with ID: {}", id);
            return faqService.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            log.error("Error fetching FAQ with ID: {}", id, e);
            throw e;
        }
    }
    
    @PostMapping
    @Operation(summary = "Create new FAQ")
    public ResponseEntity<FAQ> createFAQ(@RequestBody FAQ faq) {
        try {
            log.info("Admin creating new FAQ");
            FAQ createdFAQ = faqService.save(faq);
            return ResponseEntity.ok(createdFAQ);
        } catch (Exception e) {
            log.error("Error creating FAQ", e);
            throw e;
        }
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update FAQ")
    public ResponseEntity<FAQ> updateFAQ(@PathVariable Long id, @RequestBody FAQ faq) {
        try {
            log.info("Admin updating FAQ with ID: {}", id);
            return faqService.findById(id)
                    .map(existingFAQ -> {
                        faq.setId(id);
                        return ResponseEntity.ok(faqService.save(faq));
                    })
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            log.error("Error updating FAQ with ID: {}", id, e);
            throw e;
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete FAQ")
    public ResponseEntity<Void> deleteFAQ(@PathVariable Long id) {
        try {
            log.info("Admin deleting FAQ with ID: {}", id);
            faqService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Error deleting FAQ with ID: {}", id, e);
            throw e;
        }
    }
} 