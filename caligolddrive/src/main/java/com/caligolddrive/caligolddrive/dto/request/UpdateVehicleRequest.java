
// Fixed: UpdateVehicleRequest.java
package com.caligolddrive.caligolddrive.dto.request;

import com.caligolddrive.caligolddrive.entity.Vehicle;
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
public class UpdateVehicleRequest {
    private String name;
    private String brand;
    private String model;
    private Integer year;
    private Vehicle.VehicleType type;
    private BigDecimal pricePerDay;
    private BigDecimal pricePerHour;
    private Integer passengerCapacity;
    private String luggageCapacity;
    private String description;
    private String imageUrl;
    private List<String> additionalImages;
    private List<String> features;
    private Boolean isAvailable;
    private Boolean isFeatured;
}