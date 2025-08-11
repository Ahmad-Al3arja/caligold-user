package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.dto.response.ApiResponse;
import com.caligolddrive.caligolddrive.entity.Review;
import com.caligolddrive.caligolddrive.service.ReviewService;
import com.caligolddrive.caligolddrive.service.FileStorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/admin/reviews")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin Review Management", description = "Admin review management operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminReviewController {
    
    private final ReviewService reviewService;
    private final FileStorageService fileStorageService;
    
    @GetMapping
    @Operation(summary = "Get all reviews (admin)")
    public ResponseEntity<Page<Review>> getAllReviews(Pageable pageable) {
        try {
            log.info("Admin fetching all reviews");
            Page<Review> reviews = reviewService.getAllReviews(pageable);
            return ResponseEntity.ok(reviews);
        } catch (Exception e) {
            log.error("Error fetching reviews for admin", e);
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get review by ID (admin)")
    public ResponseEntity<Review> getReviewById(@PathVariable Long id) {
        try {
            log.info("Admin fetching review with ID: {}", id);
            return reviewService.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            log.error("Error fetching review with ID: {}", id, e);
            throw e;
        }
    }
    
    @PostMapping
    @Operation(summary = "Create new review")
    public ResponseEntity<ApiResponse> createReview(
            @RequestParam("customerName") String customerName,
            @RequestParam(value = "customerLocation", required = false) String customerLocation,
            @RequestParam("rating") Integer rating,
            @RequestParam("comment") String comment,
            @RequestParam(value = "serviceType", required = false) String serviceType,
            @RequestParam(value = "isFeatured", required = false) String isFeatured,
            @RequestParam(value = "isApproved", required = false) String isApproved,
            @RequestParam(value = "isActive", required = false) String isActive,
            @RequestParam(value = "displayOrder", required = false) Integer displayOrder,
            @RequestParam(value = "avatar", required = false) MultipartFile avatar) {
        try {
            log.info("Admin creating new review for customer: {}", customerName);
            log.info("Review data - customerLocation: {}, rating: {}, serviceType: {}, isFeatured: {}, isApproved: {}, isActive: {}, displayOrder: {}", 
                    customerLocation, rating, serviceType, isFeatured, isApproved, isActive, displayOrder);
            
            // Validate required fields
            if (customerName == null || customerName.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(ApiResponse.builder()
                        .success(false)
                        .message("Customer name is required")
                        .build());
            }
            
            if (rating == null || rating < 1 || rating > 5) {
                return ResponseEntity.badRequest().body(ApiResponse.builder()
                        .success(false)
                        .message("Rating must be between 1 and 5")
                        .build());
            }
            
            if (comment == null || comment.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(ApiResponse.builder()
                        .success(false)
                        .message("Comment is required")
                        .build());
            }
            
            String avatarUrl = null;
            if (avatar != null && !avatar.isEmpty()) {
                avatarUrl = fileStorageService.storeFile(avatar);
                log.info("Avatar uploaded: {}", avatarUrl);
            }
            
            Review review = Review.builder()
                    .customerName(customerName)
                    .customerLocation(customerLocation)
                    .customerAvatarUrl(avatarUrl)
                    .rating(rating)
                    .comment(comment)
                    .serviceType(serviceType)
                    .isFeatured(isFeatured != null ? Boolean.parseBoolean(isFeatured) : false)
                    .isApproved(isApproved != null ? Boolean.parseBoolean(isApproved) : false)
                    .isActive(isActive != null ? Boolean.parseBoolean(isActive) : true)
                    .displayOrder(displayOrder != null ? displayOrder : 0)
                    .build();
            
            log.info("About to save review: {}", review);
            Review createdReview = reviewService.save(review);
            log.info("Review saved successfully with ID: {}", createdReview.getId());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.builder()
                    .success(true)
                    .message("Review created successfully")
                    .data(createdReview)
                    .build());
        } catch (Exception e) {
            log.error("Error creating review", e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Error creating review: " + e.getMessage())
                    .build());
        }
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update review")
    public ResponseEntity<ApiResponse> updateReview(
            @PathVariable Long id,
            @RequestParam("customerName") String customerName,
            @RequestParam(value = "customerLocation", required = false) String customerLocation,
            @RequestParam("rating") Integer rating,
            @RequestParam("comment") String comment,
            @RequestParam(value = "serviceType", required = false) String serviceType,
            @RequestParam(value = "isFeatured", required = false) String isFeatured,
            @RequestParam(value = "isApproved", required = false) String isApproved,
            @RequestParam(value = "isActive", required = false) String isActive,
            @RequestParam(value = "displayOrder", required = false) Integer displayOrder,
            @RequestParam(value = "avatar", required = false) MultipartFile avatar) {
        try {
            log.info("Admin updating review with ID: {}", id);
            
            Review existingReview = reviewService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
            
            // Handle avatar update
            String avatarUrl = existingReview.getCustomerAvatarUrl();
            if (avatar != null && !avatar.isEmpty()) {
                // Delete old avatar if exists
                if (avatarUrl != null) {
                    fileStorageService.deleteFile(avatarUrl);
                }
                // Upload new avatar
                avatarUrl = fileStorageService.storeFile(avatar);
            }
            
            existingReview.setCustomerName(customerName);
            existingReview.setCustomerLocation(customerLocation);
            existingReview.setCustomerAvatarUrl(avatarUrl);
            existingReview.setRating(rating);
            existingReview.setComment(comment);
            existingReview.setServiceType(serviceType);
            if (isFeatured != null) existingReview.setIsFeatured(Boolean.parseBoolean(isFeatured));
            if (isApproved != null) existingReview.setIsApproved(Boolean.parseBoolean(isApproved));
            if (isActive != null) existingReview.setIsActive(Boolean.parseBoolean(isActive));
            if (displayOrder != null) existingReview.setDisplayOrder(displayOrder);
            
            Review updatedReview = reviewService.save(existingReview);
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Review updated successfully")
                    .data(updatedReview)
                    .build());
        } catch (Exception e) {
            log.error("Error updating review with ID: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Error updating review: " + e.getMessage())
                    .build());
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete review")
    public ResponseEntity<ApiResponse> deleteReview(@PathVariable Long id) {
        try {
            log.info("Admin deleting review with ID: {}", id);
            
            Review review = reviewService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
            
            // Delete associated avatar if exists
            if (review.getCustomerAvatarUrl() != null) {
                fileStorageService.deleteFile(review.getCustomerAvatarUrl());
            }
            
            reviewService.deleteById(id);
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Review deleted successfully")
                    .build());
        } catch (Exception e) {
            log.error("Error deleting review with ID: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Error deleting review: " + e.getMessage())
                    .build());
        }
    }
    

} 