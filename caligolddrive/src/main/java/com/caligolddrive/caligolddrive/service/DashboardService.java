package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.dto.response.DashboardStatsResponse;
import com.caligolddrive.caligolddrive.entity.Booking;
import com.caligolddrive.caligolddrive.entity.ContactSubmission;
import com.caligolddrive.caligolddrive.entity.Role;
import com.caligolddrive.caligolddrive.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {
    
    private final BookingRepository bookingRepository;
    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;
    private final ContactSubmissionRepository contactSubmissionRepository;
    private final ReviewRepository reviewRepository;
    
    public DashboardStatsResponse getDashboardStats() {
        LocalDateTime oneMonthAgo = LocalDateTime.now().minusMonths(1);
        
        return DashboardStatsResponse.builder()
                .totalBookings(bookingRepository.count())
                .pendingBookings(bookingRepository.countByStatus(Booking.BookingStatus.PENDING))
                .confirmedBookings(bookingRepository.countByStatus(Booking.BookingStatus.CONFIRMED))
                .completedBookings(bookingRepository.countByStatus(Booking.BookingStatus.COMPLETED))
                .totalVehicles(vehicleRepository.count())
                .availableVehicles(vehicleRepository.countByIsAvailableTrue())
                .totalCustomers(userRepository.countByRoles_Name(Role.RoleName.ROLE_USER))
                .totalServices(serviceRepository.count())
                .newContactSubmissions(contactSubmissionRepository.countByStatus(ContactSubmission.Status.NEW))
                .totalRevenue(calculateTotalRevenue())
                .monthlyRevenue(calculateMonthlyRevenue(oneMonthAgo))
                .averageRating(reviewRepository.getAverageRating())
                .totalReviews(reviewRepository.count())
                .build();
    }
    
    public Object getRecentBookings() {
        return bookingRepository.findTop10ByOrderByCreatedAtDesc();
    }
    
    public Object getRevenueAnalytics(int days) {
        // Implementation for revenue analytics
        return "Revenue analytics for " + days + " days";
    }
    
    private BigDecimal calculateTotalRevenue() {
        try {
            // Calculate total revenue from ALL bookings (not just completed)
            List<Booking> allBookings = bookingRepository.findAll();
            
            BigDecimal totalRevenue = allBookings.stream()
                    .map(booking -> booking.getFinalPrice() != null ? booking.getFinalPrice() : 
                                   (booking.getEstimatedPrice() != null ? booking.getEstimatedPrice() : BigDecimal.ZERO))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            return totalRevenue;
        } catch (Exception e) {
            // Return 0 if there's an error or no bookings
            return BigDecimal.ZERO;
        }
    }
    
    private BigDecimal calculateMonthlyRevenue(LocalDateTime since) {
        try {
            // Calculate monthly revenue from bookings created since the given date
            List<Booking> recentBookings = bookingRepository.findAll().stream()
                    .filter(booking -> booking.getCreatedAt() != null && booking.getCreatedAt().isAfter(since))
                    .toList();
            
            BigDecimal monthlyRevenue = recentBookings.stream()
                    .map(booking -> booking.getFinalPrice() != null ? booking.getFinalPrice() : 
                                   (booking.getEstimatedPrice() != null ? booking.getEstimatedPrice() : BigDecimal.ZERO))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            return monthlyRevenue;
        } catch (Exception e) {
            // Return 0 if there's an error or no bookings
            return BigDecimal.ZERO;
        }
    }
} 