
// Fixed: VehicleService.java (add @Slf4j)
package com.caligolddrive.caligolddrive.service;

import com.caligolddrive.caligolddrive.dto.request.CreateVehicleRequest;
import com.caligolddrive.caligolddrive.dto.request.UpdateVehicleRequest;
import com.caligolddrive.caligolddrive.dto.response.VehicleResponse;
import com.caligolddrive.caligolddrive.entity.Vehicle;
import com.caligolddrive.caligolddrive.exception.ResourceNotFoundException;
import com.caligolddrive.caligolddrive.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class VehicleService {
    
    private final VehicleRepository vehicleRepository;
    private final ImageUrlService imageUrlService;
    
    // Keep your existing methods
    public List<Vehicle> findAll() {
        return vehicleRepository.findAll();
    }

    public Optional<Vehicle> findById(Long id) {
        return vehicleRepository.findById(id);
    }

    public Vehicle save(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void deleteById(Long id) {
        vehicleRepository.deleteById(id);
    }
    
    // Enhanced methods with DTOs and caching
    @CacheEvict(value = {"availableVehicles", "featuredVehicles", "vehicleDetails"}, allEntries = true)
    public VehicleResponse createVehicle(CreateVehicleRequest request) {
        log.info("Creating vehicle with request: {}", request);
        
        try {
            Vehicle vehicle = Vehicle.builder()
                    .name(request.getName())
                    .brand(request.getBrand())
                    .model(request.getModel())
                    .year(request.getYear())
                    .type(request.getType())
                    .pricePerDay(request.getPricePerDay())
                    .pricePerHour(request.getPricePerHour())
                    .passengerCapacity(request.getPassengerCapacity())
                    .luggageCapacity(request.getLuggageCapacity())
                    .description(request.getDescription())
                    .imageUrl(request.getImageUrl())
                    .additionalImages(request.getAdditionalImages())
                    .features(request.getFeatures())
                    .isAvailable(true)
                    .isFeatured(request.getIsFeatured() != null ? request.getIsFeatured() : false)
                    .build();
            
            log.info("Built vehicle object: {}", vehicle);
            
            Vehicle savedVehicle = vehicleRepository.save(vehicle);
            log.info("Successfully saved vehicle with ID: {}", savedVehicle.getId());
            
            return mapToVehicleResponse(savedVehicle);
        } catch (Exception e) {
            log.error("Error creating vehicle: {}", e.getMessage(), e);
            throw e;
        }
    }
    
    @CacheEvict(value = {"availableVehicles", "featuredVehicles", "vehicleDetails"}, allEntries = true)
    public VehicleResponse updateVehicle(Long vehicleId, UpdateVehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + vehicleId));
        
        // Update fields if provided
        if (request.getName() != null) vehicle.setName(request.getName());
        if (request.getBrand() != null) vehicle.setBrand(request.getBrand());
        if (request.getModel() != null) vehicle.setModel(request.getModel());
        if (request.getYear() != null) vehicle.setYear(request.getYear());
        if (request.getType() != null) vehicle.setType(request.getType());
        if (request.getPricePerDay() != null) vehicle.setPricePerDay(request.getPricePerDay());
        if (request.getPricePerHour() != null) vehicle.setPricePerHour(request.getPricePerHour());
        if (request.getPassengerCapacity() != null) vehicle.setPassengerCapacity(request.getPassengerCapacity());
        if (request.getLuggageCapacity() != null) vehicle.setLuggageCapacity(request.getLuggageCapacity());
        if (request.getDescription() != null) vehicle.setDescription(request.getDescription());
        if (request.getImageUrl() != null) vehicle.setImageUrl(request.getImageUrl());
        if (request.getAdditionalImages() != null) vehicle.setAdditionalImages(request.getAdditionalImages());
        if (request.getFeatures() != null) vehicle.setFeatures(request.getFeatures());
        if (request.getIsAvailable() != null) vehicle.setIsAvailable(request.getIsAvailable());
        if (request.getIsFeatured() != null) vehicle.setIsFeatured(request.getIsFeatured());
        
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        log.info("Updated vehicle with id: {}", updatedVehicle.getId());
        
        return mapToVehicleResponse(updatedVehicle);
    }
    
    @Transactional(readOnly = true)
    // FIXED: Removed @Cacheable to avoid serialization issues
    public VehicleResponse getVehicleWithDetails(Long vehicleId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + vehicleId));
        return mapToVehicleResponse(vehicle);
    }
    
    @Transactional(readOnly = true)
    public Page<VehicleResponse> getAllVehiclesWithDetails(Pageable pageable) {
        return vehicleRepository.findAll(pageable)
                .map(this::mapToVehicleResponse);
    }
    
    @Transactional(readOnly = true)
    // FIXED: Removed @Cacheable to avoid serialization issues
    public Page<VehicleResponse> getAvailableVehicles(Pageable pageable) {
        return vehicleRepository.findByIsAvailableTrue(pageable)
                .map(this::mapToVehicleResponse);
    }
    
    @Transactional(readOnly = true)
    // FIXED: Removed @Cacheable to avoid serialization issues
    public List<VehicleResponse> getFeaturedVehicles() {
        return vehicleRepository.findByIsFeaturedTrueAndIsAvailableTrue()
                .stream()
                .map(this::mapToVehicleResponse)
                .collect(Collectors.toList());
    }
    
    @CacheEvict(value = {"availableVehicles", "featuredVehicles", "vehicleDetails"}, allEntries = true)
    public VehicleResponse toggleAvailability(Long vehicleId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + vehicleId));
        vehicle.setIsAvailable(!vehicle.getIsAvailable());
        Vehicle updated = vehicleRepository.save(vehicle);
        return mapToVehicleResponse(updated);
    }
    
    @CacheEvict(value = {"availableVehicles", "featuredVehicles", "vehicleDetails"}, allEntries = true)
    public VehicleResponse toggleFeatured(Long vehicleId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + vehicleId));
        vehicle.setIsFeatured(!vehicle.getIsFeatured());
        Vehicle updated = vehicleRepository.save(vehicle);
        return mapToVehicleResponse(updated);
    }
    
    @CacheEvict(value = {"availableVehicles", "featuredVehicles", "vehicleDetails"}, allEntries = true)
    public void deleteVehicle(Long vehicleId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + vehicleId));
        
        // Delete images from Cloudinary if they exist
        try {
            if (vehicle.getImageUrl() != null) {
                imageUrlService.deleteImage(vehicle.getImageUrl());
            }
            
            if (vehicle.getAdditionalImages() != null) {
                for (String imageUrl : vehicle.getAdditionalImages()) {
                    imageUrlService.deleteImage(imageUrl);
                }
            }
        } catch (Exception e) {
            log.warn("Failed to delete some images for vehicle {}: {}", vehicleId, e.getMessage());
        }
        
        vehicleRepository.deleteById(vehicleId);
        log.info("Deleted vehicle with id: {}", vehicleId);
    }
    
    private VehicleResponse mapToVehicleResponse(Vehicle vehicle) {
        return VehicleResponse.builder()
                .id(vehicle.getId())
                .name(vehicle.getName())
                .brand(vehicle.getBrand())
                .model(vehicle.getModel())
                .year(vehicle.getYear())
                .type(vehicle.getType())
                .pricePerDay(vehicle.getPricePerDay())
                .pricePerHour(vehicle.getPricePerHour())
                .passengerCapacity(vehicle.getPassengerCapacity())
                .luggageCapacity(vehicle.getLuggageCapacity())
                .description(vehicle.getDescription())
                .imageUrl(imageUrlService.getDisplayUrl(vehicle.getImageUrl()))
                .additionalImages(vehicle.getAdditionalImages() != null ? 
                    vehicle.getAdditionalImages().stream()
                        .map(imageUrlService::getDisplayUrl)
                        .collect(Collectors.toList()) : null)
                .features(vehicle.getFeatures())
                .isAvailable(vehicle.getIsAvailable())
                .isFeatured(vehicle.getIsFeatured())
                .createdAt(vehicle.getCreatedAt())
                .updatedAt(vehicle.getUpdatedAt())
                .build();
    }
}