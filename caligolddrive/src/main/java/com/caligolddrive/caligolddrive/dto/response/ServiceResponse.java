
// Fixed: ServiceResponse.java
package com.caligolddrive.caligolddrive.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceResponse {
    private Long id;
    private String title;
    private String description;
    private String shortDescription;
    private String iconEmoji;
    private String imageUrl;
    private BigDecimal basePrice;
    private List<String> features;
    private Boolean isActive;
    private Boolean isFeatured;
    private Integer displayOrder;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}