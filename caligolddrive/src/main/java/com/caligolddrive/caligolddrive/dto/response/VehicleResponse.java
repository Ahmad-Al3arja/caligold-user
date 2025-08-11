
// Fixed: VehicleResponse.java
package com.caligolddrive.caligolddrive.dto.response;

import com.caligolddrive.caligolddrive.entity.Vehicle;
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleResponse {
    private Long id;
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
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}