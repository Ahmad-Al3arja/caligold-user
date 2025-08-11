// Fixed AdminDashboardController.java
package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.dto.response.DashboardStatsResponse;
import com.caligolddrive.caligolddrive.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/dashboard") // Changed from "/api/admin/dashboard"
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin Dashboard", description = "Admin dashboard operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminDashboardController {
    
    private final DashboardService dashboardService;
    
    @GetMapping("/stats")
    @Operation(summary = "Get dashboard statistics")
    public ResponseEntity<DashboardStatsResponse> getDashboardStats() {
        try {
            log.info("Fetching dashboard statistics");
            DashboardStatsResponse stats = dashboardService.getDashboardStats();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            log.error("Error fetching dashboard statistics", e);
            throw e;
        }
    }
    
    @GetMapping("/recent-bookings")
    @Operation(summary = "Get recent bookings")
    public ResponseEntity<?> getRecentBookings() {
        try {
            log.info("Fetching recent bookings");
            return ResponseEntity.ok(dashboardService.getRecentBookings());
        } catch (Exception e) {
            log.error("Error fetching recent bookings", e);
            throw e;
        }
    }
    
    @GetMapping("/revenue-analytics")
    @Operation(summary = "Get revenue analytics")
    public ResponseEntity<?> getRevenueAnalytics(
            @RequestParam(defaultValue = "30") int days) {
        try {
            log.info("Fetching revenue analytics for {} days", days);
            return ResponseEntity.ok(dashboardService.getRevenueAnalytics(days));
        } catch (Exception e) {
            log.error("Error fetching revenue analytics", e);
            throw e;
        }
    }
}
