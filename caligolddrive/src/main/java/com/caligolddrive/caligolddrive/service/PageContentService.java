
// Enhanced PageContentService.java
package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.dto.response.PageContentResponse;
import com.caligolddrive.caligolddrive.entity.PageContent;
import com.caligolddrive.caligolddrive.repository.PageContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PageContentService {
    
    private final PageContentRepository pageContentRepository;

    // Existing methods
    public List<PageContent> findAll() {
        return pageContentRepository.findAll();
    }

    public Optional<PageContent> findById(Long id) {
        return pageContentRepository.findById(id);
    }

    public Optional<PageContent> findByPageName(String pageName) {
        return pageContentRepository.findByPageName(pageName);
    }

    @Transactional
    public PageContent save(PageContent pageContent) {
        return pageContentRepository.save(pageContent);
    }

    @Transactional
    public void deleteById(Long id) {
        pageContentRepository.deleteById(id);
    }

    // New methods for frontend
    @Cacheable(value = "pageContent", key = "#pageName")
    public PageContentResponse getPageContentByName(String pageName) {
        PageContent content = pageContentRepository.findByPageNameAndIsPublishedTrue(pageName)
                .orElseThrow(() -> new RuntimeException("Page content not found: " + pageName));
        return mapToPageContentResponse(content);
    }

    private PageContentResponse mapToPageContentResponse(PageContent content) {
        return PageContentResponse.builder()
                .id(content.getId())
                .pageName(content.getPageName())
                .pageTitle(content.getPageTitle())
                .metaDescription(content.getMetaDescription())
                .sections(content.getSections())
                .isPublished(content.getIsPublished())
                .createdAt(content.getCreatedAt())
                .updatedAt(content.getUpdatedAt())
                .build();
    }
}