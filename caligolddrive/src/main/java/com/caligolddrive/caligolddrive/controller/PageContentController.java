// Fixed PageContentController.java
package com.caligolddrive.caligolddrive.controller;

import com.caligolddrive.caligolddrive.entity.PageContent;
import com.caligolddrive.caligolddrive.service.PageContentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/page-contents") // Changed from "/api/page-contents"
@Slf4j
public class PageContentController {
    private final PageContentService pageContentService;

    @Autowired
    public PageContentController(PageContentService pageContentService) {
        this.pageContentService = pageContentService;
    }

    @GetMapping
    public List<PageContent> getAllPageContents() {
        log.info("Fetching all page contents");
        return pageContentService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PageContent> getPageContentById(@PathVariable Long id) {
        log.info("Fetching page content with ID: {}", id);
        return pageContentService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{pageName}")
    public ResponseEntity<PageContent> getPageContentByPageName(@PathVariable String pageName) {
        log.info("Fetching page content by name: {}", pageName);
        return pageContentService.findByPageName(pageName)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public PageContent createPageContent(@RequestBody PageContent pageContent) {
        log.info("Creating new page content");
        return pageContentService.save(pageContent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PageContent> updatePageContent(@PathVariable Long id, @RequestBody PageContent pageContent) {
        log.info("Updating page content with ID: {}", id);
        return pageContentService.findById(id)
                .map(existingPageContent -> {
                    pageContent.setId(id);
                    return ResponseEntity.ok(pageContentService.save(pageContent));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePageContent(@PathVariable Long id) {
        log.info("Deleting page content with ID: {}", id);
        if (pageContentService.findById(id).isPresent()) {
            pageContentService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}