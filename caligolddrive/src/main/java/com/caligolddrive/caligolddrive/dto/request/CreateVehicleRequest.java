// Fixed: CreateVehicleRequest.java
package com.caligolddrive.caligolddrive.dto.request;

import com.caligolddrive.caligolddrive.entity.Vehicle;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateVehicleRequest {
    
    @NotBlank(message = "Vehicle name is required")
    @Size(max = 100, message = "Vehicle name must not exceed 100 characters")
    private String name;
    
    @NotBlank(message = "Brand is required")
    @Size(max = 50, message = "Brand must not exceed 50 characters")
    private String brand;
    
    @NotBlank(message = "Model is required")
    @Size(max = 50, message = "Model must not exceed 50 characters")
    private String model;
    
    @NotNull(message = "Year is required")
    @Min(value = 2000, message = "Year must be 2000 or later")
    @Max(value = 2030, message = "Year must be 2030 or earlier")
    private Integer year;
    
    @NotNull(message = "Vehicle type is required")
    private Vehicle.VehicleType type;
    
    @NotNull(message = "Price per day is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price per day must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Price format is invalid")
    private BigDecimal pricePerDay;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "Price per hour must be greater than 0")
    @Digits(integer = 8, fraction = 2, message = "Price format is invalid")
    private BigDecimal pricePerHour;
    
    @NotNull(message = "Passenger capacity is required")
    @Min(value = 1, message = "Passenger capacity must be at least 1")
    @Max(value = 50, message = "Passenger capacity must not exceed 50")
    private Integer passengerCapacity;
    
    @Size(max = 100, message = "Luggage capacity must not exceed 100 characters")
    private String luggageCapacity;
    
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;
    
    @NotBlank(message = "Image URL is required")
    private String imageUrl;
    
    private List<String> additionalImages;
    private List<String> features;
    private Boolean isFeatured = false;
}