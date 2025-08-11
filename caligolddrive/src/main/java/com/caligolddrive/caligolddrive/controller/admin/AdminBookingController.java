package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.entity.Booking;
import com.caligolddrive.caligolddrive.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/bookings")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin Booking Management", description = "Admin booking management operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminBookingController {
    
    private final BookingService bookingService;
    
    @GetMapping
    @Operation(summary = "Get all bookings (admin)")
    public ResponseEntity<Page<Booking>> getAllBookings(Pageable pageable) {
        try {
            log.info("Admin fetching all bookings");
            Page<Booking> bookings = bookingService.getAllBookings(pageable);
            return ResponseEntity.ok(bookings);
        } catch (Exception e) {
            log.error("Error fetching bookings for admin", e);
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID (admin)")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        try {
            log.info("Admin fetching booking with ID: {}", id);
            Booking booking = bookingService.getBookingById(id);
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            log.error("Error fetching booking with ID: {}", id, e);
            throw e;
        }
    }
    
    @PutMapping("/{id}/status")
    @Operation(summary = "Update booking status")
    public ResponseEntity<Booking> updateBookingStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        try {
            log.info("Admin updating booking status with ID: {} to {}", id, status);
            Booking booking = bookingService.updateBookingStatus(id, status);
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            log.error("Error updating booking status with ID: {}", id, e);
            throw e;
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete booking")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        try {
            log.info("Admin deleting booking with ID: {}", id);
            bookingService.deleteBooking(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Error deleting booking with ID: {}", id, e);
            throw e;
        }
    }
    
    @GetMapping("/stats")
    @Operation(summary = "Get booking statistics")
    public ResponseEntity<Object> getBookingStats() {
        try {
            log.info("Admin fetching booking statistics");
            Object stats = bookingService.getBookingStatistics();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            log.error("Error fetching booking statistics", e);
            throw e;
        }
    }
} 