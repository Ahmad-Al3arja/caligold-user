
// Fixed: PublicBookingRequest.java
package com.caligolddrive.caligolddrive.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PublicBookingRequest {
    
    @NotBlank(message = "First name is required")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Valid email is required")
    private String email;
    
    @NotBlank(message = "Phone number is required")
    private String phone;
    
    @NotBlank(message = "Pickup location is required")
    private String pickupLocation;
    
    private String pickupDetails;
    
    @NotBlank(message = "Drop-off location is required")
    private String dropoffLocation;
    
    private String dropoffDetails;
    
    @NotNull(message = "Pickup date and time is required")
    @Future(message = "Pickup time must be in the future")
    private LocalDateTime pickupDateTime;
    
    private LocalDateTime returnDateTime;
    
    @Min(value = 1, message = "At least 1 passenger is required")
    @Max(value = 50, message = "Maximum 50 passengers allowed")
    private Integer passengerCount = 1;
    
    private Boolean isRoundTrip = false;
    
    private String specialRequests;
    
    private String serviceType;
    
    private Integer durationHours;
    
    private Long vehicleId;
    
    private BigDecimal totalAmount;
}