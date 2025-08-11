
// Fixed AdminVehicleController.java
package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.dto.request.CreateVehicleRequest;
import com.caligolddrive.caligolddrive.dto.request.UpdateVehicleRequest;
import com.caligolddrive.caligolddrive.dto.response.VehicleResponse;
import com.caligolddrive.caligolddrive.entity.Vehicle;
import com.caligolddrive.caligolddrive.service.VehicleService;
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

@RestController
@RequestMapping("/admin/vehicles") // Changed from "/api/admin/vehicles"
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin Vehicle Management", description = "Admin vehicle management operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminVehicleController {
    
    private final VehicleService vehicleService;
    
    @GetMapping
    @Operation(summary = "Get all vehicles (admin)")
    public ResponseEntity<Page<VehicleResponse>> getAllVehicles(Pageable pageable) {
        try {
            log.info("Admin fetching all vehicles");
            Page<VehicleResponse> vehicles = vehicleService.getAllVehiclesWithDetails(pageable);
            return ResponseEntity.ok(vehicles);
        } catch (Exception e) {
            log.error("Error fetching vehicles for admin", e);
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get vehicle by ID (admin)")
    public ResponseEntity<VehicleResponse> getVehicleById(@PathVariable Long id) {
        try {
            log.info("Admin fetching vehicle with ID: {}", id);
            VehicleResponse vehicle = vehicleService.getVehicleWithDetails(id);
            return ResponseEntity.ok(vehicle);
        } catch (Exception e) {
            log.error("Error fetching vehicle with ID: {}", id, e);
            throw e;
        }
    }
    
    @PostMapping
    @Operation(summary = "Create new vehicle")
    public ResponseEntity<VehicleResponse> createVehicle(@Valid @RequestBody CreateVehicleRequest request) {
        try {
            log.info("Admin creating new vehicle: {}", request.getName());
            VehicleResponse vehicle = vehicleService.createVehicle(request);
            return new ResponseEntity<>(vehicle, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Error creating vehicle", e);
            throw e;
        }
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update vehicle")
    public ResponseEntity<VehicleResponse> updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody UpdateVehicleRequest request) {
        try {
            log.info("Admin updating vehicle with ID: {}", id);
            VehicleResponse vehicle = vehicleService.updateVehicle(id, request);
            return ResponseEntity.ok(vehicle);
        } catch (Exception e) {
            log.error("Error updating vehicle with ID: {}", id, e);
            throw e;
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete vehicle")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        try {
            log.info("Admin deleting vehicle with ID: {}", id);
            vehicleService.deleteVehicle(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Error deleting vehicle with ID: {}", id, e);
            throw e;
        }
    }
    
    @PatchMapping("/{id}/toggle-availability")
    @Operation(summary = "Toggle vehicle availability")
    public ResponseEntity<VehicleResponse> toggleAvailability(@PathVariable Long id) {
        try {
            log.info("Admin toggling availability for vehicle with ID: {}", id);
            VehicleResponse vehicle = vehicleService.toggleAvailability(id);
            return ResponseEntity.ok(vehicle);
        } catch (Exception e) {
            log.error("Error toggling availability for vehicle with ID: {}", id, e);
            throw e;
        }
    }
    
    @PatchMapping("/{id}/toggle-featured")
    @Operation(summary = "Toggle vehicle featured status")
    public ResponseEntity<VehicleResponse> toggleFeatured(@PathVariable Long id) {
        try {
            log.info("Admin toggling featured status for vehicle with ID: {}", id);
            VehicleResponse vehicle = vehicleService.toggleFeatured(id);
            return ResponseEntity.ok(vehicle);
        } catch (Exception e) {
            log.error("Error toggling featured status for vehicle with ID: {}", id, e);
            throw e;
        }
    }
}