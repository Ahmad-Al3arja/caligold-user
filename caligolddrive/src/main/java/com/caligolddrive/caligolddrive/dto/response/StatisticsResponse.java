package com.caligolddrive.caligolddrive.dto.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatisticsResponse {
    private Integer totalCustomers;
    private Integer totalBookings;
    private Integer totalVehicles;
    private Integer totalServiceAreas;
    private Integer totalAirports;
    private Integer totalCities;
    private Double averageRating;
    private Integer totalReviews;
} 