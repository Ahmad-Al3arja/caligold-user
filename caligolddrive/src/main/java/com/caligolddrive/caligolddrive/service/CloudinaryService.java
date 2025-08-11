package com.caligolddrive.caligolddrive.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@Slf4j
public class CloudinaryService {
    
    private final Cloudinary cloudinary;
    
    @Autowired
    public CloudinaryService(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }
    
    /**
     * Upload an image to Cloudinary with optimization
     */
    public String uploadImage(MultipartFile file) throws IOException {
        try {
            log.info("Uploading image to Cloudinary: {}", file.getOriginalFilename());
            
            Map<String, Object> uploadOptions = ObjectUtils.asMap(
                "resource_type", "image",
                "transformation", "q_auto,f_auto",
                "folder", "cali-gold-drive"
            );
            
            Map<String, Object> result = cloudinary.uploader().upload(file.getBytes(), uploadOptions);
            String publicId = (String) result.get("public_id");
            String url = (String) result.get("secure_url");
            
            log.info("Image uploaded successfully. Public ID: {}, URL: {}", publicId, url);
            return url;
            
        } catch (IOException e) {
            log.error("Failed to upload image to Cloudinary: {}", e.getMessage());
            throw e;
        }
    }
    
    /**
     * Delete an image from Cloudinary using its public ID
     */
    public boolean deleteImage(String publicId) {
        try {
            log.info("Deleting image from Cloudinary: {}", publicId);
            
            Map<String, Object> result = cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
            String deletionResult = (String) result.get("result");
            
            boolean success = "ok".equals(deletionResult);
            log.info("Image deletion result: {}", success ? "SUCCESS" : "FAILED");
            
            return success;
            
        } catch (IOException e) {
            log.error("Failed to delete image from Cloudinary: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Extract public ID from Cloudinary URL
     */
    public String extractPublicId(String cloudinaryUrl) {
        if (cloudinaryUrl == null || !cloudinaryUrl.contains("cloudinary.com")) {
            return null;
        }
        
        try {
            // Extract public ID from URL like: https://res.cloudinary.com/dd643wsb0/image/upload/v1234567890/cali-gold-drive/filename.jpg
            String[] parts = cloudinaryUrl.split("/upload/");
            if (parts.length > 1) {
                String afterUpload = parts[1];
                // Remove version prefix if present (v1234567890/)
                if (afterUpload.contains("/")) {
                    String[] versionParts = afterUpload.split("/", 2);
                    if (versionParts.length > 1) {
                        return versionParts[1].replaceAll("\\.(jpg|jpeg|png|gif|webp)$", "");
                    }
                }
                return afterUpload.replaceAll("\\.(jpg|jpeg|png|gif|webp)$", "");
            }
        } catch (Exception e) {
            log.warn("Could not extract public ID from URL: {}", cloudinaryUrl);
        }
        
        return null;
    }
    
    /**
     * Get optimized URL with Cloudinary transformations
     */
    public String getOptimizedUrl(String originalUrl) {
        if (originalUrl == null) {
            return null;
        }
        
        // If it's already a Cloudinary URL, add optimization
        if (originalUrl.contains("cloudinary.com")) {
            // Check if already has transformations
            if (originalUrl.contains("/q_auto") || originalUrl.contains("/f_auto")) {
                return originalUrl;
            }
            
            // Add optimization transformations
            return originalUrl.replace("/upload/", "/upload/q_auto,f_auto/");
        }
        
        // If it's a local path, return as is (for backward compatibility)
        return originalUrl;
    }
    
    /**
     * Check if URL is a Cloudinary URL
     */
    public boolean isCloudinaryUrl(String url) {
        return url != null && url.contains("cloudinary.com");
    }
    
    /**
     * Upload image and return both URL and public ID
     */
    public Map<String, String> uploadImageWithPublicId(MultipartFile file) throws IOException {
        try {
            log.info("Uploading image to Cloudinary with public ID: {}", file.getOriginalFilename());
            
            Map<String, Object> uploadOptions = ObjectUtils.asMap(
                "resource_type", "image",
                "transformation", "q_auto,f_auto",
                "folder", "cali-gold-drive"
            );
            
            Map<String, Object> result = cloudinary.uploader().upload(file.getBytes(), uploadOptions);
            String publicId = (String) result.get("public_id");
            String url = (String) result.get("secure_url");
            
            log.info("Image uploaded successfully. Public ID: {}, URL: {}", publicId, url);
            
            return Map.of(
                "url", url,
                "publicId", publicId
            );
            
        } catch (IOException e) {
            log.error("Failed to upload image to Cloudinary: {}", e.getMessage());
            throw e;
        }
    }
}
