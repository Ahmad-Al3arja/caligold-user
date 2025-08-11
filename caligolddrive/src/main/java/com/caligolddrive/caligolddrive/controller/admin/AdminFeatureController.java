package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.dto.response.ApiResponse;
import com.caligolddrive.caligolddrive.dto.response.FeatureResponse;
import com.caligolddrive.caligolddrive.entity.Feature;
import com.caligolddrive.caligolddrive.service.FeatureService;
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

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/admin/features")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin Feature Management", description = "Admin feature management operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminFeatureController {
    
    private final FeatureService featureService;
    private final FileStorageService fileStorageService;
    
    @GetMapping
    @Operation(summary = "Get all features (admin)")
    public ResponseEntity<Page<FeatureResponse>> getAllFeatures(Pageable pageable) {
        try {
            log.info("Admin fetching all features");
            Page<FeatureResponse> features = featureService.getAllFeatures(pageable);
            return ResponseEntity.ok(features);
        } catch (Exception e) {
            log.error("Error fetching features for admin", e);
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get feature by ID (admin)")
    public ResponseEntity<FeatureResponse> getFeatureById(@PathVariable Long id) {
        try {
            log.info("Admin fetching feature with ID: {}", id);
            FeatureResponse feature = featureService.getFeatureById(id);
            return ResponseEntity.ok(feature);
        } catch (Exception e) {
            log.error("Error fetching feature with ID: {}", id, e);
            throw e;
        }
    }
    
    @PostMapping
    @Operation(summary = "Create new feature")
    public ResponseEntity<ApiResponse> createFeature(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("icon") String icon,
            @RequestParam("displayOrder") Integer displayOrder,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        try {
            log.info("Admin creating new feature: {}", title);
            
            String imageUrl = null;
            if (image != null && !image.isEmpty()) {
                imageUrl = fileStorageService.storeFile(image);
            }
            
            Feature feature = new Feature();
            feature.setTitle(title);
            feature.setDescription(description);
            feature.setIcon(icon);
            feature.setDisplayOrder(displayOrder);
            feature.setImageUrl(imageUrl);
            feature.setIsActive(true);
            
            FeatureResponse createdFeature = featureService.createFeature(feature);
            
            return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.builder()
                    .success(true)
                    .message("Feature created successfully")
                    .data(createdFeature)
                    .build());
        } catch (Exception e) {
            log.error("Error creating feature", e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Error creating feature: " + e.getMessage())
                    .build());
        }
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update feature")
    public ResponseEntity<ApiResponse> updateFeature(
            @PathVariable Long id,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("icon") String icon,
            @RequestParam("displayOrder") Integer displayOrder,
            @RequestParam(value = "image", required = false) MultipartFile image) {
        try {
            log.info("Admin updating feature with ID: {}", id);
            
            Feature existingFeature = featureService.getFeatureEntityById(id);
            
            // Handle image update
            String imageUrl = existingFeature.getImageUrl();
            if (image != null && !image.isEmpty()) {
                // Delete old image if exists
                if (imageUrl != null) {
                    fileStorageService.deleteFile(imageUrl);
                }
                // Upload new image
                imageUrl = fileStorageService.storeFile(image);
            }
            
            existingFeature.setTitle(title);
            existingFeature.setDescription(description);
            existingFeature.setIcon(icon);
            existingFeature.setDisplayOrder(displayOrder);
            existingFeature.setImageUrl(imageUrl);
            
            FeatureResponse updatedFeature = featureService.updateFeature(existingFeature);
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Feature updated successfully")
                    .data(updatedFeature)
                    .build());
        } catch (Exception e) {
            log.error("Error updating feature with ID: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Error updating feature: " + e.getMessage())
                    .build());
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete feature")
    public ResponseEntity<ApiResponse> deleteFeature(@PathVariable Long id) {
        try {
            log.info("Admin deleting feature with ID: {}", id);
            
            Feature feature = featureService.getFeatureEntityById(id);
            
            // Delete associated image if exists
            if (feature.getImageUrl() != null) {
                fileStorageService.deleteFile(feature.getImageUrl());
            }
            
            featureService.deleteFeature(id);
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Feature deleted successfully")
                    .build());
        } catch (Exception e) {
            log.error("Error deleting feature with ID: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Error deleting feature: " + e.getMessage())
                    .build());
        }
    }
    
    @PatchMapping("/{id}/toggle-active")
    @Operation(summary = "Toggle feature active status")
    public ResponseEntity<ApiResponse> toggleActive(@PathVariable Long id) {
        try {
            log.info("Admin toggling active status for feature with ID: {}", id);
            FeatureResponse feature = featureService.toggleActive(id);
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Feature status updated successfully")
                    .data(feature)
                    .build());
        } catch (Exception e) {
            log.error("Error toggling active status for feature with ID: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Error updating feature status: " + e.getMessage())
                    .build());
        }
    }
} 