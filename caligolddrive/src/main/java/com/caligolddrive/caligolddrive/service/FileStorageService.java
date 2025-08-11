package com.caligolddrive.caligolddrive.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@Slf4j
public class FileStorageService {

    @Autowired
    private CloudinaryService cloudinaryService;

    @Value("${file.upload.allowed-types}")
    private String allowedTypes;

    @Value("${file.upload.max-size}")
    private long maxSize;

    public String storeFile(MultipartFile file) throws IOException {
        // Validate file
        validateFile(file);

        // Upload to Cloudinary
        log.info("Uploading file to Cloudinary: {}", file.getOriginalFilename());
        String cloudinaryUrl = cloudinaryService.uploadImage(file);
        log.info("File uploaded to Cloudinary successfully: {}", cloudinaryUrl);
        
        return cloudinaryUrl;
    }

    public void deleteFile(String filePath) throws IOException {
        if (filePath != null && cloudinaryService.isCloudinaryUrl(filePath)) {
            // Delete from Cloudinary
            String publicId = cloudinaryService.extractPublicId(filePath);
            if (publicId != null) {
                log.info("Deleting file from Cloudinary: {}", publicId);
                boolean deleted = cloudinaryService.deleteImage(publicId);
                if (!deleted) {
                    log.warn("Failed to delete file from Cloudinary: {}", publicId);
                }
            }
        }
    }

    public boolean fileExists(String filePath) {
        // For Cloudinary URLs, we assume they exist (Cloudinary handles 404s)
        return filePath != null && cloudinaryService.isCloudinaryUrl(filePath);
    }

    private void validateFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("File is empty");
        }

        if (file.getSize() > maxSize) {
            throw new IOException("File size exceeds maximum allowed size of " + (maxSize / 1024 / 1024) + "MB");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            throw new IOException("Invalid filename");
        }

        String fileExtension = getFileExtension(originalFilename).toLowerCase();
        if (!allowedTypes.contains(fileExtension)) {
            throw new IOException("File type not allowed. Allowed types: " + allowedTypes);
        }
    }

    private String getFileExtension(String filename) {
        if (filename == null || filename.lastIndexOf(".") == -1) {
            return "";
        }
        return filename.substring(filename.lastIndexOf(".") + 1);
    }
} 