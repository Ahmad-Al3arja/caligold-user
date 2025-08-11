
// Fixed ServiceController.java
package com.caligolddrive.caligolddrive.controller;

import com.caligolddrive.caligolddrive.entity.Service;
import com.caligolddrive.caligolddrive.service.ServiceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services") // Changed from "/api/services"
@Slf4j
public class ServiceController {
    private final ServiceService serviceService;

    @Autowired
    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping
    public List<Service> getAllServices() {
        log.info("Fetching all services");
        return serviceService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Service> getServiceById(@PathVariable Long id) {
        log.info("Fetching service with ID: {}", id);
        return serviceService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Service createService(@RequestBody Service service) {
        log.info("Creating new service");
        return serviceService.save(service);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Service> updateService(@PathVariable Long id, @RequestBody Service service) {
        log.info("Updating service with ID: {}", id);
        return serviceService.findById(id)
                .map(existingService -> {
                    service.setId(id);
                    return ResponseEntity.ok(serviceService.save(service));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        log.info("Deleting service with ID: {}", id);
        if (serviceService.findById(id).isPresent()) {
            serviceService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}