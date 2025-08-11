// Fixed PublicContentController.java
package com.caligolddrive.caligolddrive.controller.publicapi;

import com.caligolddrive.caligolddrive.dto.response.VehicleResponse;
import com.caligolddrive.caligolddrive.dto.response.ServiceResponse;
import com.caligolddrive.caligolddrive.dto.response.FAQResponse;
import com.caligolddrive.caligolddrive.dto.response.PageContentResponse;
import com.caligolddrive.caligolddrive.dto.response.HomepageResponse;
import com.caligolddrive.caligolddrive.dto.response.FeatureResponse;
import com.caligolddrive.caligolddrive.dto.response.ReviewResponse;
import com.caligolddrive.caligolddrive.dto.response.ServiceAreaResponse;
import com.caligolddrive.caligolddrive.dto.response.StatisticsResponse;
import com.caligolddrive.caligolddrive.service.VehicleService;
import com.caligolddrive.caligolddrive.service.ServiceService;
import com.caligolddrive.caligolddrive.service.FAQService;
import com.caligolddrive.caligolddrive.service.PageContentService;
import com.caligolddrive.caligolddrive.service.HomepageService;
import com.caligolddrive.caligolddrive.service.FeatureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public") // Changed from "/api/public"
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Public Content", description = "Public content operations")
public class PublicContentController {
    
    private final VehicleService vehicleService;
    private final ServiceService serviceService;
    private final FAQService faqService;
    private final PageContentService pageContentService;
    private final HomepageService homepageService;
    private final FeatureService featureService;
    
    @GetMapping("/homepage")
    @Operation(summary = "Get homepage content")
    public HomepageResponse getHomepageContent() {
        try {
            log.info("Fetching homepage content");
            HomepageResponse response = homepageService.getHomepageContent();
            log.info("Homepage content fetched successfully");
            return response;
        } catch (Exception e) {
            log.error("Error fetching homepage content", e);
            throw e;
        }
    }
    
    @GetMapping("/features")
    @Operation(summary = "Get all features")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public List<FeatureResponse> getAllFeatures() {
        try {
            log.info("Fetching all features");
            return featureService.getAllActiveFeatures();
        } catch (Exception e) {
            log.error("Error fetching features", e);
            throw e;
        }
    }
    
    @GetMapping("/reviews")
    @Operation(summary = "Get customer reviews")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public List<ReviewResponse> getCustomerReviews() {
        try {
            log.info("Fetching customer reviews");
            return homepageService.getCustomerReviews();
        } catch (Exception e) {
            log.error("Error fetching customer reviews", e);
            throw e;
        }
    }
    
    @GetMapping("/service-areas")
    @Operation(summary = "Get service areas")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public List<ServiceAreaResponse> getServiceAreas() {
        try {
            log.info("Fetching service areas");
            return homepageService.getServiceAreas();
        } catch (Exception e) {
            log.error("Error fetching service areas", e);
            throw e;
        }
    }
    
    @GetMapping("/statistics")
    @Operation(summary = "Get company statistics")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public StatisticsResponse getCompanyStatistics() {
        try {
            log.info("Fetching company statistics");
            return homepageService.getCompanyStatistics();
        } catch (Exception e) {
            log.error("Error fetching company statistics", e);
            throw e;
        }
    }

    @GetMapping("/vehicles")
    @Operation(summary = "Get all available vehicles")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public ResponseEntity<Page<VehicleResponse>> getAvailableVehicles(Pageable pageable) {
        try {
            log.info("Fetching available vehicles");
            Page<VehicleResponse> vehicles = vehicleService.getAvailableVehicles(pageable);
            return ResponseEntity.ok(vehicles);
        } catch (Exception e) {
            log.error("Error fetching available vehicles", e);
            throw e;
        }
    }
    
    @GetMapping("/vehicles/featured")
    @Operation(summary = "Get featured vehicles")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public ResponseEntity<List<VehicleResponse>> getFeaturedVehicles() {
        try {
            log.info("Fetching featured vehicles");
            List<VehicleResponse> vehicles = vehicleService.getFeaturedVehicles();
            return ResponseEntity.ok(vehicles);
        } catch (Exception e) {
            log.error("Error fetching featured vehicles", e);
            throw e;
        }
    }
    
    @GetMapping("/vehicles/{id}")
    @Operation(summary = "Get vehicle by ID")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public ResponseEntity<VehicleResponse> getVehicleById(@PathVariable Long id) {
        try {
            log.info("Fetching vehicle with ID: {}", id);
            VehicleResponse vehicle = vehicleService.getVehicleWithDetails(id);
            return ResponseEntity.ok(vehicle);
        } catch (Exception e) {
            log.error("Error fetching vehicle with ID: {}", id, e);
            throw e;
        }
    }
    
    @GetMapping("/services")
    @Operation(summary = "Get all active services")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public ResponseEntity<List<ServiceResponse>> getActiveServices() {
        try {
            log.info("Fetching active services");
            List<ServiceResponse> services = serviceService.getActiveServices();
            return ResponseEntity.ok(services);
        } catch (Exception e) {
            log.error("Error fetching active services", e);
            throw e;
        }
    }
    
    @GetMapping("/services/{id}")
    @Operation(summary = "Get service by ID")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public ResponseEntity<ServiceResponse> getServiceById(@PathVariable Long id) {
        try {
            log.info("Fetching service with ID: {}", id);
            ServiceResponse service = serviceService.getServiceWithDetails(id);
            return ResponseEntity.ok(service);
        } catch (Exception e) {
            log.error("Error fetching service with ID: {}", id, e);
            throw e;
        }
    }
    
    @GetMapping("/faqs")
    @Operation(summary = "Get all active FAQs")
    // FIXED: Removed @Cacheable to avoid serialization issues
    public ResponseEntity<List<FAQResponse>> getActiveFAQs() {
        try {
            log.info("Fetching active FAQs");
            List<FAQResponse> faqs = faqService.getActiveFAQs();
            return ResponseEntity.ok(faqs);
        } catch (Exception e) {
            log.error("Error fetching active FAQs", e);
            throw e;
        }
    }
    
    @GetMapping("/content/{pageName}")
    @Operation(summary = "Get page content by name")
    @Cacheable(value = "pageContent", key = "#pageName")
    public ResponseEntity<PageContentResponse> getPageContent(@PathVariable String pageName) {
        try {
            log.info("Fetching page content for: {}", pageName);
            PageContentResponse content = pageContentService.getPageContentByName(pageName);
            return ResponseEntity.ok(content);
        } catch (Exception e) {
            log.error("Error fetching page content for: {}", pageName, e);
            throw e;
        }
    }
}