package com.caligolddrive.caligolddrive.controller.publicapi;

import com.caligolddrive.caligolddrive.dto.request.PaymentConfirmationRequest;
import com.caligolddrive.caligolddrive.dto.request.PublicBookingRequest;
import com.caligolddrive.caligolddrive.dto.request.PublicContactRequest;
import com.caligolddrive.caligolddrive.dto.response.ApiResponse;
import com.caligolddrive.caligolddrive.entity.Booking;
import com.caligolddrive.caligolddrive.entity.ContactSubmission;
import com.caligolddrive.caligolddrive.service.BookingService;
import com.caligolddrive.caligolddrive.service.ContactSubmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/public") // Changed from "/api/public" since context-path already adds /api
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Public Booking", description = "Public booking and contact operations")
public class PublicBookingController {
    
    private final BookingService bookingService;
    private final ContactSubmissionService contactSubmissionService;
    
    @PostMapping("/bookings")
    @Operation(summary = "Submit a booking request")
    public ResponseEntity<ApiResponse> submitBooking(@Valid @RequestBody PublicBookingRequest request) {
        try {
            log.info("Received booking request for: {} {}", request.getFirstName(), request.getLastName());
            
            // Create booking with PENDING status
            Booking booking = Booking.builder()
                    .bookingReference(generateBookingReference())
                    .customerFirstName(request.getFirstName())
                    .customerLastName(request.getLastName())
                    .customerEmail(request.getEmail())
                    .customerPhone(request.getPhone())
                    .pickupLocation(request.getPickupLocation())
                    .pickupDetails(request.getPickupDetails())
                    .dropoffLocation(request.getDropoffLocation())
                    .dropoffDetails(request.getDropoffDetails())
                    .pickupDateTime(request.getPickupDateTime())
                    .returnDateTime(request.getReturnDateTime())
                    .passengerCount(request.getPassengerCount())
                    .isRoundTrip(request.getIsRoundTrip())
                    .specialRequests(request.getSpecialRequests())
                    .serviceType(request.getServiceType())
                    .durationHours(request.getDurationHours())
                    .estimatedPrice(request.getTotalAmount())
                    .finalPrice(request.getTotalAmount())
                    .status(Booking.BookingStatus.PENDING)
                    .paymentStatus(Booking.PaymentStatus.PENDING)
                    .build();
                    
            Booking savedBooking = bookingService.save(booking);
            
            log.info("New booking request submitted: {}", savedBooking.getBookingReference());
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Booking request submitted successfully. You will be contacted shortly to confirm details and pricing.")
                    .data(savedBooking.getBookingReference())
                    .build());
                    
        } catch (Exception e) {
            log.error("Error submitting booking request", e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.builder()
                            .success(false)
                            .message("Failed to submit booking request. Please try again.")
                            .build());
        }
    }

    @PostMapping("/bookings/confirm-payment")
    @Operation(summary = "Confirm payment for a booking")
    public ResponseEntity<ApiResponse> confirmPayment(@Valid @RequestBody PaymentConfirmationRequest request) {
        try {
            log.info("Confirming payment for booking: {}", request.getBookingReference());
            
            // Find the booking by reference
            Optional<Booking> bookingOpt = bookingService.findByBookingReference(request.getBookingReference());
            
            if (bookingOpt.isEmpty()) {
                return ResponseEntity.badRequest().body(ApiResponse.builder()
                        .success(false)
                        .message("Booking not found with reference: " + request.getBookingReference())
                        .build());
            }
            
            Booking booking = bookingOpt.get();
            
            // Update booking with payment information
            booking.setPaymentIntentId(request.getPaymentIntentId());
            booking.setFinalPrice(request.getTotalAmount());
            booking.setPaymentStatus(Booking.PaymentStatus.PAID);
            booking.setStatus(Booking.BookingStatus.CONFIRMED);
            
            // Update additional details if provided
            if (request.getServiceType() != null) {
                booking.setServiceType(request.getServiceType());
            }
            if (request.getDurationHours() != null) {
                booking.setDurationHours(request.getDurationHours());
            }
            
            Booking savedBooking = bookingService.save(booking);
            
            log.info("Payment confirmed for booking: {} - Amount: ${}", 
                    savedBooking.getBookingReference(), savedBooking.getFinalPrice());
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Payment confirmed successfully!")
                    .data(savedBooking)
                    .build());
                    
        } catch (Exception e) {
            log.error("Error confirming payment", e);
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Failed to confirm payment: " + e.getMessage())
                    .build());
        }
    }
    
    @PostMapping("/contact")
    @Operation(summary = "Submit a contact form")
    public ResponseEntity<ApiResponse> submitContact(@Valid @RequestBody PublicContactRequest request) {
        try {
            log.info("Received contact submission from: {}", request.getEmail());
            
            ContactSubmission submission = ContactSubmission.builder()
                    .name(request.getName())
                    .email(request.getEmail())
                    .phoneNumber(request.getPhoneNumber())
                    .subject(request.getSubject())
                    .message(request.getMessage())
                    .status(ContactSubmission.Status.NEW)
                    .build();
                    
            ContactSubmission saved = contactSubmissionService.save(submission);
            
            log.info("New contact submission received from: {}", saved.getEmail());
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("Thank you for contacting us! We will get back to you soon.")
                    .build());
                    
        } catch (Exception e) {
            log.error("Error submitting contact form", e);
            return ResponseEntity.badRequest()
                    .body(ApiResponse.builder()
                            .success(false)
                            .message("Failed to submit contact form. Please try again.")
                            .build());
        }
    }
    
    private String generateBookingReference() {
        return "CG" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}