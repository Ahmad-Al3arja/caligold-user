package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.dto.request.CreateServiceRequest;
import com.caligolddrive.caligolddrive.dto.request.UpdateServiceRequest;
import com.caligolddrive.caligolddrive.entity.Service;
import com.caligolddrive.caligolddrive.service.ServiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/services")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin Service Management", description = "Admin service management operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminServiceController {
    
    private final ServiceService serviceService;
    
    @GetMapping
    @Operation(summary = "Get all services (admin)")
    public ResponseEntity<Page<Service>> getAllServices(Pageable pageable) {
        try {
            log.info("Admin fetching all services");
            Page<Service> services = serviceService.getAllServices(pageable);
            return ResponseEntity.ok(services);
        } catch (Exception e) {
            log.error("Error fetching services for admin", e);
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get service by ID (admin)")
    public ResponseEntity<Service> getServiceById(@PathVariable Long id) {
        try {
            log.info("Admin fetching service with ID: {}", id);
            Service service = serviceService.getServiceById(id);
            return ResponseEntity.ok(service);
        } catch (Exception e) {
            log.error("Error fetching service with ID: {}", id, e);
            throw e;
        }
    }
    
    @PostMapping
    @Operation(summary = "Create new service")
    public ResponseEntity<Service> createService(@Valid @RequestBody CreateServiceRequest request) {
        try {
            log.info("Admin creating new service: {}", request.getTitle());
            Service createdService = serviceService.createService(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdService);
        } catch (Exception e) {
            log.error("Error creating service", e);
            throw e;
        }
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update service")
    public ResponseEntity<Service> updateService(
            @PathVariable Long id,
            @Valid @RequestBody UpdateServiceRequest request) {
        try {
            log.info("Admin updating service with ID: {}", id);
            Service updatedService = serviceService.updateService(id, request);
            return ResponseEntity.ok(updatedService);
        } catch (Exception e) {
            log.error("Error updating service with ID: {}", id, e);
            throw e;
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete service")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        try {
            log.info("Admin deleting service with ID: {}", id);
            serviceService.deleteService(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Error deleting service with ID: {}", id, e);
            throw e;
        }
    }
    
    @PatchMapping("/{id}/toggle-status")
    @Operation(summary = "Toggle service active status")
    public ResponseEntity<Service> toggleServiceStatus(@PathVariable Long id) {
        try {
            log.info("Admin toggling service status with ID: {}", id);
            Service service = serviceService.toggleServiceStatus(id);
            return ResponseEntity.ok(service);
        } catch (Exception e) {
            log.error("Error toggling service status with ID: {}", id, e);
            throw e;
        }
    }
} 