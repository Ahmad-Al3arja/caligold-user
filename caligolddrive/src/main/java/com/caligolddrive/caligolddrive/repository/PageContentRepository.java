
// Enhanced PageContentRepository.java
package com.caligolddrive.caligolddrive.repository;

import com.caligolddrive.caligolddrive.entity.PageContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PageContentRepository extends JpaRepository<PageContent, Long> {
    Optional<PageContent> findByPageName(String pageName);
    Optional<PageContent> findByPageNameAndIsPublishedTrue(String pageName);
}
