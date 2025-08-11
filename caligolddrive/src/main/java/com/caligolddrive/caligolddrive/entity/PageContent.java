
// Fixed PageContent.java - Add EAGER fetch for collections
package com.caligolddrive.caligolddrive.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "page_contents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class PageContent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "page_name", unique = true, nullable = false)
    private String pageName;

    @Column(name = "page_title")
    private String pageTitle;

    @Column(name = "meta_description")
    private String metaDescription;

    // FIXED: Add EAGER fetch for collections to avoid LazyInitializationException
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "page_content_sections", joinColumns = @JoinColumn(name = "page_content_id"))
    @MapKeyColumn(name = "section_key")
    @Column(name = "section_value", columnDefinition = "TEXT")
    private Map<String, String> sections;

    @Column(name = "is_published")
    private Boolean isPublished = true;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getPageName() { return pageName; }
    public String getPageTitle() { return pageTitle; }
    public String getMetaDescription() { return metaDescription; }
    public java.util.Map<String, String> getSections() { return sections; }
    public Boolean getIsPublished() { return isPublished; }
    public java.time.LocalDateTime getCreatedAt() { return createdAt; }
    public java.time.LocalDateTime getUpdatedAt() { return updatedAt; }
}