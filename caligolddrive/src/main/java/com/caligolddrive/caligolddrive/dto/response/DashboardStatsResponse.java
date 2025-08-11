
// Fixed: DashboardStatsResponse.java
package com.caligolddrive.caligolddrive.dto.response;

import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsResponse {
    private long totalBookings;
    private long pendingBookings;
    private long confirmedBookings;
    private long completedBookings;
    private long totalVehicles;
    private long availableVehicles;
    private long totalCustomers;
    private long totalServices;
    private long newContactSubmissions;
    private BigDecimal totalRevenue;
    private BigDecimal monthlyRevenue;
    private Double averageRating;
    private long totalReviews;
}