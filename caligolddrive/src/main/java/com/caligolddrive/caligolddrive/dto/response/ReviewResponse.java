package com.caligolddrive.caligolddrive.dto.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {
    private Long id;
    private String customerName;
    private String customerLocation;
    private String reviewText;
    private Integer rating;
    private String serviceType;
    private String imageUrl;
    private LocalDateTime createdAt;
    private Boolean isActive;
    private Boolean isFeatured;
} 