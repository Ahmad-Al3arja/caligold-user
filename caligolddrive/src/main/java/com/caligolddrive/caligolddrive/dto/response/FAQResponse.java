
// Fixed: FAQResponse.java
package com.caligolddrive.caligolddrive.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FAQResponse {
    private Long id;
    private String question;
    private String answer;
    private String iconEmoji;
    private String category;
    private Integer displayOrder;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}