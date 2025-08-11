package com.caligolddrive.caligolddrive.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ImageUrlService {
    
    @Autowired
    private CloudinaryService cloudinaryService;
    
    @Value("${server.servlet.context-path:/api}")
    private String contextPath;
    
    @Value("${server.port:8080}")
    private String serverPort;
    
    /**
     * Get optimized image URL (Cloudinary only)
     */
    public String getOptimizedImageUrl(String imagePath) {
        if (imagePath == null || imagePath.trim().isEmpty()) {
            return null;
        }
        
        // If it's already a Cloudinary URL, optimize it
        if (cloudinaryService.isCloudinaryUrl(imagePath)) {
            return cloudinaryService.getOptimizedUrl(imagePath);
        }
        
        // If it's already a full URL, return as is
        if (imagePath.startsWith("http://") || imagePath.startsWith("https://")) {
            return imagePath;
        }
        
        // If it's not a Cloudinary URL, return as is (could be a placeholder or external URL)
        return imagePath;
    }
    
    /**
     * Check if an image URL is from Cloudinary
     */
    public boolean isCloudinaryImage(String imagePath) {
        return cloudinaryService.isCloudinaryUrl(imagePath);
    }
    
    /**
     * Check if an image URL is from local storage (deprecated - all images now use Cloudinary)
     */
    public boolean isLocalImage(String imagePath) {
        // All images now use Cloudinary, no local storage
        return false;
    }
    
    /**
     * Get image URL for display (with optimization for Cloudinary)
     */
    public String getDisplayUrl(String imagePath) {
        String optimizedUrl = getOptimizedImageUrl(imagePath);
        
        if (optimizedUrl != null && cloudinaryService.isCloudinaryUrl(optimizedUrl)) {
            // Add additional Cloudinary transformations for display
            if (!optimizedUrl.contains("/q_auto") || !optimizedUrl.contains("/f_auto")) {
                optimizedUrl = cloudinaryService.getOptimizedUrl(optimizedUrl);
            }
        }
        
        return optimizedUrl;
    }
    
    /**
     * Delete an image (Cloudinary only)
     */
    public void deleteImage(String imagePath) {
        if (imagePath == null) {
            return;
        }
        
        try {
            if (cloudinaryService.isCloudinaryUrl(imagePath)) {
                // Delete from Cloudinary
                String publicId = cloudinaryService.extractPublicId(imagePath);
                if (publicId != null) {
                    cloudinaryService.deleteImage(publicId);
                }
            } else {
                log.warn("Cannot delete non-Cloudinary image: {}", imagePath);
            }
        } catch (Exception e) {
            log.error("Failed to delete image: {}", imagePath, e);
        }
    }
}
