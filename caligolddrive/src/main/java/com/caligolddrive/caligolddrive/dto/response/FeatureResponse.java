// Fixed FeatureResponse.java
package com.caligolddrive.caligolddrive.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeatureResponse implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @JsonProperty("id")
    private Long id;
    
    @JsonProperty("title")
    private String title;
    
    @JsonProperty("description")
    private String description;
    
    @JsonProperty("icon")
    private String icon;
    
    @JsonProperty("imageUrl")
    private String imageUrl;
    
    @JsonProperty("displayOrder")
    private Integer displayOrder;
}