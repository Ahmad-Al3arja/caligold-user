package com.caligolddrive.caligolddrive.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentConfirmationRequest {
    
    @NotBlank(message = "Payment intent ID is required")
    private String paymentIntentId;
    
    @NotBlank(message = "Booking reference is required")
    private String bookingReference;
    
    @NotNull(message = "Total amount is required")
    private BigDecimal totalAmount;
    
    @NotBlank(message = "Customer email is required")
    private String customerEmail;
    
    @NotBlank(message = "Customer name is required")
    private String customerName;
    
    private String vehicleId;
    
    private String vehicleName;
    
    private Integer durationHours;
    
    private String serviceType;
} 