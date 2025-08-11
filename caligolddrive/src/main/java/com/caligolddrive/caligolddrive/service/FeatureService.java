package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.dto.response.FeatureResponse;
import com.caligolddrive.caligolddrive.entity.Feature;
import com.caligolddrive.caligolddrive.exception.ResourceNotFoundException;
import com.caligolddrive.caligolddrive.repository.FeatureRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class FeatureService {
    
    private final FeatureRepository featureRepository;
    private final ImageUrlService imageUrlService;
    
    public List<FeatureResponse> getAllActiveFeatures() {
        log.info("Fetching all active features");
        
        try {
            List<Feature> features = featureRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
            
            if (features.isEmpty()) {
                log.info("No features found in database, returning default features");
                return getDefaultFeatures();
            }
            
            return features.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());
                    
        } catch (Exception e) {
            log.warn("Error fetching features from database, returning defaults", e);
            return getDefaultFeatures();
        }
    }
    
    private FeatureResponse convertToResponse(Feature feature) {
        return new FeatureResponse(
            feature.getId(),
            feature.getTitle(),
            feature.getDescription(),
            feature.getIcon(),
            imageUrlService.getDisplayUrl(feature.getImageUrl()),
            feature.getDisplayOrder()
        );
    }
    
    // Admin methods
    public List<FeatureResponse> getAllFeatures() {
        log.info("Admin fetching all features");
        List<Feature> features = featureRepository.findAllByOrderByDisplayOrderAsc();
        return features.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public Page<FeatureResponse> getAllFeatures(Pageable pageable) {
        log.info("Admin fetching all features with pagination");
        Page<Feature> features = featureRepository.findAll(pageable);
        return features.map(this::convertToResponse);
    }
    
    public FeatureResponse getFeatureById(Long id) {
        log.info("Fetching feature with ID: {}", id);
        Feature feature = featureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feature not found with id: " + id));
        return convertToResponse(feature);
    }
    
    public Feature getFeatureEntityById(Long id) {
        log.info("Fetching feature entity with ID: {}", id);
        return featureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feature not found with id: " + id));
    }
    
    public FeatureResponse createFeature(Feature feature) {
        log.info("Creating new feature: {}", feature.getTitle());
        Feature savedFeature = featureRepository.save(feature);
        return convertToResponse(savedFeature);
    }
    
    public FeatureResponse updateFeature(Feature feature) {
        log.info("Updating feature with ID: {}", feature.getId());
        if (!featureRepository.existsById(feature.getId())) {
            throw new ResourceNotFoundException("Feature not found with id: " + feature.getId());
        }
        Feature savedFeature = featureRepository.save(feature);
        return convertToResponse(savedFeature);
    }
    
    public void deleteFeature(Long id) {
        log.info("Deleting feature with ID: {}", id);
        Feature feature = featureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feature not found with id: " + id));
        
        // Delete image from Cloudinary if it exists
        try {
            if (feature.getImageUrl() != null) {
                imageUrlService.deleteImage(feature.getImageUrl());
            }
        } catch (Exception e) {
            log.warn("Failed to delete image for feature {}: {}", id, e.getMessage());
        }
        
        featureRepository.deleteById(id);
    }
    
    public FeatureResponse toggleActive(Long id) {
        log.info("Toggling active status for feature with ID: {}", id);
        Feature feature = getFeatureEntityById(id);
        feature.setIsActive(!feature.getIsActive());
        Feature savedFeature = featureRepository.save(feature);
        return convertToResponse(savedFeature);
    }
    
    private List<FeatureResponse> getDefaultFeatures() {
        return List.of(
            new FeatureResponse(1L, "100% Pet-Friendly", "No Extra Charges", "🐾", "https://res.cloudinary.com/dd643wsb0/image/upload/v1/cali-gold-drive/features/pet-friendly.jpg", 1),
            new FeatureResponse(2L, "Driver Choice", "Male & Female Drivers", "👥", "https://res.cloudinary.com/dd643wsb0/image/upload/v1/cali-gold-drive/features/driver-choice.jpg", 2),
            new FeatureResponse(3L, "Flexible Payment", "Multiple Options", "💳", "https://res.cloudinary.com/dd643wsb0/image/upload/v1/cali-gold-drive/features/payment.jpg", 3),
            new FeatureResponse(4L, "Flight Tracking", "No Delay Fees", "✈️", "https://res.cloudinary.com/dd643wsb0/image/upload/v1/cali-gold-drive/features/flight-tracking.jpg", 4),
            new FeatureResponse(5L, "Safety First", "Vetted Drivers", "🛡️", "https://res.cloudinary.com/dd643wsb0/image/upload/v1/cali-gold-drive/features/safety.jpg", 5),
            new FeatureResponse(6L, "Premium Fleet", "Luxury Vehicles", "🚗", "https://res.cloudinary.com/dd643wsb0/image/upload/v1/cali-gold-drive/features/premium-fleet.jpg", 6)
        );
    }
} 