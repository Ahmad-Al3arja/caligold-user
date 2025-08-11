// Enhanced FAQService.java
package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.dto.response.FAQResponse;
import com.caligolddrive.caligolddrive.entity.FAQ;
import com.caligolddrive.caligolddrive.repository.FAQRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FAQService {
    
    private final FAQRepository faqRepository;

    // Existing methods
    public List<FAQ> findAll() {
        return faqRepository.findAll();
    }

    public Optional<FAQ> findById(Long id) {
        return faqRepository.findById(id);
    }

    @Transactional
    public FAQ save(FAQ faq) {
        return faqRepository.save(faq);
    }

    @Transactional
    public void deleteById(Long id) {
        faqRepository.deleteById(id);
    }

    // New methods for frontend
    // FIXED: Removed @Cacheable to avoid serialization issues
    public List<FAQResponse> getActiveFAQs() {
        return faqRepository.findByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToFAQResponse)
                .collect(Collectors.toList());
    }

    private FAQResponse mapToFAQResponse(FAQ faq) {
        return FAQResponse.builder()
                .id(faq.getId())
                .question(faq.getQuestion())
                .answer(faq.getAnswer())
                .iconEmoji(faq.getIconEmoji())
                .category(faq.getCategory())
                .displayOrder(faq.getDisplayOrder())
                .isActive(faq.getIsActive())
                .createdAt(faq.getCreatedAt())
                .updatedAt(faq.getUpdatedAt())
                .build();
    }
    
    public Page<FAQ> getAllFAQs(Pageable pageable) {
        return faqRepository.findAll(pageable);
    }
}
