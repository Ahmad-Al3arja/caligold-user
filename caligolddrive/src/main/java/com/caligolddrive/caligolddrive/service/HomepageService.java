package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.dto.response.*;
import com.caligolddrive.caligolddrive.entity.Review;
import com.caligolddrive.caligolddrive.repository.ReviewRepository;
import com.caligolddrive.caligolddrive.repository.BookingRepository;
import com.caligolddrive.caligolddrive.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class HomepageService {
    
    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final VehicleRepository vehicleRepository;
    private final ImageUrlService imageUrlService;
    
    public HomepageResponse getHomepageContent() {
        log.info("Building homepage content - SIMPLIFIED VERSION");
        
        // Return a simple working response without database calls
        return HomepageResponse.builder()
                .reviews(Arrays.asList()) // Empty list for now
                .serviceAreas(Arrays.asList()) // Empty list for now
                .statistics(StatisticsResponse.builder()
                    .totalCustomers(100)
                    .totalBookings(500)
                    .totalVehicles(10)
                    .totalServiceAreas(4)
                    .totalAirports(8)
                    .totalCities(50)
                    .averageRating(5.0)
                    .totalReviews(50)
                    .build())
                .heroTitle("Your Ride. Your Way. Always Gold.")
                .heroSubtitle("Premium ride service across Southern California")
                .heroDescription("Airport • Events • Errands • Pet Friendly – No Extra Fees")
                .ctaTitle("Prefer to Call or Message Directly?")
                .ctaSubtitle("Our team is available 24/7 for immediate assistance")
                .build();
    }
    

    
    public List<ReviewResponse> getCustomerReviews() {
        log.info("Fetching customer reviews");
        
        // Get reviews from database, fallback to static data
        List<Review> reviews;
        try {
            reviews = reviewRepository.findByIsApprovedTrueOrderByCreatedAtDesc();
        } catch (Exception e) {
            log.warn("Could not fetch reviews from database, using static data", e);
            reviews = new ArrayList<>();
        }
        
        if (reviews.isEmpty()) {
            // Return static reviews if no database reviews
            return Arrays.asList(
                ReviewResponse.builder()
                    .id(1L)
                    .customerName("Marcus T.")
                    .customerLocation("Los Angeles, CA")
                    .reviewText("They picked me up from LAX right on time. I had two large bags and my puppy with me, and they handled everything perfectly. Gold-level service with no hidden fees - exactly as promised!")
                    .rating(5)
                    .serviceType("Airport Pickup")
                    .imageUrl("/assets/avatars/customer-marcus-t.jpg")
                    .isActive(true)
                    .isFeatured(true)
                    .build(),
                    
                ReviewResponse.builder()
                    .id(2L)
                    .customerName("Sarah M.")
                    .customerLocation("Orange County, CA")
                    .reviewText("Amazing service! The driver was professional, the car was spotless, and they even had water and snacks ready. Will definitely use them again for all my airport transfers.")
                    .rating(5)
                    .serviceType("Airport Transfer")
                    .imageUrl("/assets/avatars/customer-marcus-t.jpg")
                    .isActive(true)
                    .isFeatured(true)
                    .build(),
                    
                ReviewResponse.builder()
                    .id(3L)
                    .customerName("David L.")
                    .customerLocation("San Diego, CA")
                    .reviewText("Best ride service I've ever used. They tracked my flight delays and adjusted pickup time automatically. No extra charges, no hassle. Highly recommend!")
                    .rating(5)
                    .serviceType("Airport Pickup")
                    .imageUrl("/assets/avatars/customer-christine-l.jpg")
                    .isActive(true)
                    .isFeatured(true)
                    .build()
            );
        }
        
        // Convert database reviews to DTOs
        return reviews.stream()
            .map(this::convertToReviewResponse)
            .collect(Collectors.toList());
    }
    
    public List<ServiceAreaResponse> getServiceAreas() {
        log.info("Fetching service areas");
        
        return Arrays.asList(
            ServiceAreaResponse.builder()
                .id(1L)
                .name("Los Angeles")
                .description("Downtown, Hollywood, Beverly Hills, Santa Monica")
                .icon("🏙️")
                .imageUrl("/assets/general/about-page-team.jpg")
                .cities(Arrays.asList("Downtown LA", "Hollywood", "Beverly Hills", "Santa Monica", "Venice", "Malibu"))
                .airports(Arrays.asList("LAX", "BUR", "LGB"))
                .displayOrder(1)
                .isActive(true)
                .build(),
                
            ServiceAreaResponse.builder()
                .id(2L)
                .name("Orange County")
                .description("Anaheim, Irvine, Newport Beach, Huntington Beach")
                .icon("🌴")
                .imageUrl("/assets/general/contact-page-bg.jpg")
                .cities(Arrays.asList("Anaheim", "Irvine", "Newport Beach", "Huntington Beach", "Costa Mesa", "Laguna Beach"))
                .airports(Arrays.asList("SNA", "LGB"))
                .displayOrder(2)
                .isActive(true)
                .build(),
                
            ServiceAreaResponse.builder()
                .id(3L)
                .name("San Diego")
                .description("Downtown, La Jolla, Mission Beach, Coronado")
                .icon("🏖️")
                .imageUrl("/assets/general/faq-policies-bg.jpg")
                .cities(Arrays.asList("Downtown San Diego", "La Jolla", "Mission Beach", "Coronado", "Gaslamp Quarter", "Old Town"))
                .airports(Arrays.asList("SAN", "CLD"))
                .displayOrder(3)
                .isActive(true)
                .build(),
                
            ServiceAreaResponse.builder()
                .id(4L)
                .name("Riverside")
                .description("Riverside, Corona, Moreno Valley, Palm Springs")
                .icon("🏔️")
                .imageUrl("/assets/general/why-choose-us-main.jpg")
                .cities(Arrays.asList("Riverside", "Corona", "Moreno Valley", "Palm Springs", "Temecula", "Murrieta"))
                .airports(Arrays.asList("ONT", "PSP"))
                .displayOrder(4)
                .isActive(true)
                .build()
        );
    }
    
    public StatisticsResponse getCompanyStatistics() {
        log.info("Fetching company statistics");
        
        // Get real statistics from database with error handling
        long totalBookings = 0;
        long totalVehicles = 0;
        long totalReviews = 0;
        Double averageRating = 5.0; // Default to 5 stars
        
        try {
            totalBookings = bookingRepository.count();
            totalVehicles = vehicleRepository.count();
            totalReviews = reviewRepository.count();
            averageRating = reviewRepository.getAverageRating();
            if (averageRating == null) {
                averageRating = 5.0; // Default to 5 stars
            }
        } catch (Exception e) {
            log.warn("Could not fetch statistics from database, using defaults", e);
        }
        
        return StatisticsResponse.builder()
                .totalCustomers((int) totalBookings) // Simplified - in real app would count unique customers
                .totalBookings((int) totalBookings)
                .totalVehicles((int) totalVehicles)
                .totalServiceAreas(4)
                .totalAirports(8)
                .totalCities(50)
                .averageRating(averageRating)
                .totalReviews((int) totalReviews)
                .build();
    }
    
    private ReviewResponse convertToReviewResponse(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .customerName(review.getCustomerName())
                .customerLocation(review.getCustomerLocation())
                .reviewText(review.getComment())
                .rating(review.getRating())
                .serviceType(review.getServiceType())
                .imageUrl(imageUrlService.getDisplayUrl(review.getCustomerAvatarUrl()))
                .createdAt(review.getCreatedAt())
                .isActive(review.getIsApproved())
                .isFeatured(review.getIsFeatured())
                .build();
    }
} 