package com.caligolddrive.caligolddrive.dto.response;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceAreaResponse {
    private Long id;
    private String name;
    private String description;
    private String icon;
    private String imageUrl;
    private List<String> cities;
    private List<String> airports;
    private Integer displayOrder;
    private Boolean isActive;
} 