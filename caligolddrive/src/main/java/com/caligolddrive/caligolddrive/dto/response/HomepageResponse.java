package com.caligolddrive.caligolddrive.dto.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HomepageResponse {
    private List<ReviewResponse> reviews;
    private List<ServiceAreaResponse> serviceAreas;
    private StatisticsResponse statistics;
    private String heroTitle;
    private String heroSubtitle;
    private String heroDescription;
    private String ctaTitle;
    private String ctaSubtitle;
} 