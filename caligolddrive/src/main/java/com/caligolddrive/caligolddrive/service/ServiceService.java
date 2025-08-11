// Enhanced ServiceService.java
package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.dto.request.CreateServiceRequest;
import com.caligolddrive.caligolddrive.dto.request.UpdateServiceRequest;
import com.caligolddrive.caligolddrive.dto.response.ServiceResponse;
import com.caligolddrive.caligolddrive.exception.ResourceNotFoundException;
import com.caligolddrive.caligolddrive.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ServiceService {
    
    private final ServiceRepository serviceRepository;
    private final ImageUrlService imageUrlService;

    // Existing methods
    public List<com.caligolddrive.caligolddrive.entity.Service> findAll() {
        return serviceRepository.findAll();
    }

    public Optional<com.caligolddrive.caligolddrive.entity.Service> findById(Long id) {
        return serviceRepository.findById(id);
    }

    @Transactional
    public com.caligolddrive.caligolddrive.entity.Service save(com.caligolddrive.caligolddrive.entity.Service service) {
        return serviceRepository.save(service);
    }

    @Transactional
    public void deleteById(Long id) {
        serviceRepository.deleteById(id);
    }

    // New methods for frontend
    // FIXED: Removed @Cacheable to avoid serialization issues
    public List<ServiceResponse> getActiveServices() {
        return serviceRepository.findByIsActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(this::mapToServiceResponse)
                .collect(Collectors.toList());
    }

    // FIXED: Removed @Cacheable to avoid serialization issues
    public ServiceResponse getServiceWithDetails(Long id) {
        com.caligolddrive.caligolddrive.entity.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
        return mapToServiceResponse(service);
    }

    private ServiceResponse mapToServiceResponse(com.caligolddrive.caligolddrive.entity.Service service) {
        return ServiceResponse.builder()
                .id(service.getId())
                .title(service.getTitle())
                .description(service.getDescription())
                .shortDescription(service.getShortDescription())
                .iconEmoji(service.getIconEmoji())
                .imageUrl(imageUrlService.getDisplayUrl(service.getImageUrl()))
                .basePrice(service.getBasePrice())
                .features(service.getFeatures())
                .isActive(service.getIsActive())
                .isFeatured(service.getIsFeatured())
                .displayOrder(service.getDisplayOrder())
                .createdAt(service.getCreatedAt())
                .updatedAt(service.getUpdatedAt())
                .build();
    }
    
    // Admin methods
    public Page<com.caligolddrive.caligolddrive.entity.Service> getAllServices(Pageable pageable) {
        return serviceRepository.findAll(pageable);
    }
    
    public com.caligolddrive.caligolddrive.entity.Service getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
    }
    
    // Overload for backward compatibility (for AdminServiceController)
    @Transactional
    @CacheEvict(value = {"activeServices", "serviceDetails"}, allEntries = true)
    public com.caligolddrive.caligolddrive.entity.Service createService(com.caligolddrive.caligolddrive.entity.Service service) {
        return serviceRepository.save(service);
    }
    
    @Transactional
    @CacheEvict(value = {"activeServices", "serviceDetails"}, allEntries = true)
    public com.caligolddrive.caligolddrive.entity.Service createService(CreateServiceRequest request) {
        log.info("Creating service with title: {}", request.getTitle());
        
        com.caligolddrive.caligolddrive.entity.Service service = com.caligolddrive.caligolddrive.entity.Service.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .shortDescription(request.getShortDescription())
                .iconEmoji(request.getIconEmoji())
                .imageUrl(request.getImageUrl())
                .basePrice(request.getBasePrice())
                .features(request.getFeatures())
                .isActive(request.getIsActive())
                .isFeatured(request.getIsFeatured())
                .displayOrder(request.getDisplayOrder())
                .build();
        
        com.caligolddrive.caligolddrive.entity.Service savedService = serviceRepository.save(service);
        log.info("Successfully created service with ID: {}", savedService.getId());
        return savedService;
    }
    
    // Overload for backward compatibility (for AdminServiceController)
    @Transactional
    @CacheEvict(value = {"activeServices", "serviceDetails"}, allEntries = true)
    public com.caligolddrive.caligolddrive.entity.Service updateService(Long id, com.caligolddrive.caligolddrive.entity.Service serviceDetails) {
        com.caligolddrive.caligolddrive.entity.Service service = getServiceById(id);
        
        service.setTitle(serviceDetails.getTitle());
        service.setDescription(serviceDetails.getDescription());
        service.setShortDescription(serviceDetails.getShortDescription());
        service.setIconEmoji(serviceDetails.getIconEmoji());
        service.setImageUrl(serviceDetails.getImageUrl());
        service.setBasePrice(serviceDetails.getBasePrice());
        service.setFeatures(serviceDetails.getFeatures());
        service.setIsActive(serviceDetails.getIsActive());
        service.setIsFeatured(serviceDetails.getIsFeatured());
        service.setDisplayOrder(serviceDetails.getDisplayOrder());
        
        return serviceRepository.save(service);
    }
    
    @Transactional
    @CacheEvict(value = {"activeServices", "serviceDetails"}, allEntries = true)
    public com.caligolddrive.caligolddrive.entity.Service updateService(Long id, UpdateServiceRequest request) {
        log.info("Updating service with ID: {}", id);
        
        com.caligolddrive.caligolddrive.entity.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        
        // Update fields if provided
        if (request.getTitle() != null) service.setTitle(request.getTitle());
        if (request.getDescription() != null) service.setDescription(request.getDescription());
        if (request.getShortDescription() != null) service.setShortDescription(request.getShortDescription());
        if (request.getIconEmoji() != null) service.setIconEmoji(request.getIconEmoji());
        if (request.getImageUrl() != null) service.setImageUrl(request.getImageUrl());
        if (request.getBasePrice() != null) service.setBasePrice(request.getBasePrice());
        if (request.getFeatures() != null) service.setFeatures(request.getFeatures());
        if (request.getIsActive() != null) service.setIsActive(request.getIsActive());
        if (request.getIsFeatured() != null) service.setIsFeatured(request.getIsFeatured());
        if (request.getDisplayOrder() != null) service.setDisplayOrder(request.getDisplayOrder());
        
        com.caligolddrive.caligolddrive.entity.Service updatedService = serviceRepository.save(service);
        log.info("Successfully updated service with ID: {}", updatedService.getId());
        return updatedService;
    }
    
    @Transactional
    @CacheEvict(value = {"activeServices", "serviceDetails"}, allEntries = true)
    public void deleteService(Long id) {
        log.info("Deleting service with ID: {}", id);
        
        com.caligolddrive.caligolddrive.entity.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        
        // Delete image from Cloudinary if it exists
        try {
            if (service.getImageUrl() != null) {
                imageUrlService.deleteImage(service.getImageUrl());
            }
        } catch (Exception e) {
            log.warn("Failed to delete image for service {}: {}", id, e.getMessage());
        }
        
        serviceRepository.deleteById(id);
        log.info("Successfully deleted service with ID: {}", id);
    }
    
    @Transactional
    @CacheEvict(value = {"activeServices", "serviceDetails"}, allEntries = true)
    public com.caligolddrive.caligolddrive.entity.Service toggleServiceStatus(Long id) {
        log.info("Toggling service status for ID: {}", id);
        
        com.caligolddrive.caligolddrive.entity.Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        
        service.setIsActive(!service.getIsActive());
        
        com.caligolddrive.caligolddrive.entity.Service updatedService = serviceRepository.save(service);
        log.info("Successfully toggled service status for ID: {}, new status: {}", id, updatedService.getIsActive());
        return updatedService;
    }
}
