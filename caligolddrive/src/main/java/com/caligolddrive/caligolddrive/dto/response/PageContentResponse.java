
// Fixed: PageContentResponse.java
package com.caligolddrive.caligolddrive.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageContentResponse {
    private Long id;
    private String pageName;
    private String pageTitle;
    private String metaDescription;
    private Map<String, String> sections;
    private Boolean isPublished;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}