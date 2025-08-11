package com.caligolddrive.caligolddrive.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateServiceRequest {
    
    @NotBlank(message = "Service title is required")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;
    
    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;
    
    @Size(max = 300, message = "Short description must not exceed 300 characters")
    private String shortDescription;
    
    @Size(max = 10, message = "Icon emoji must not exceed 10 characters")
    private String iconEmoji;
    
    private String imageUrl;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Base price must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Base price must have max 8 integer digits and 2 fractional digits")
    private BigDecimal basePrice;
    
    private List<String> features;
    
    private Boolean isActive = true;
    
    private Boolean isFeatured = false;
    
    @Min(value = 0, message = "Display order must be non-negative")
    private Integer displayOrder = 0;
} 