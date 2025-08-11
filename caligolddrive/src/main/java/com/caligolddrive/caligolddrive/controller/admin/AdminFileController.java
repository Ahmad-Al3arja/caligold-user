package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.dto.response.ApiResponse;
import com.caligolddrive.caligolddrive.service.FileStorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/files")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin File Management", description = "Admin endpoints for file upload and management")
@Slf4j
public class AdminFileController {

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping("/upload")
    @Operation(summary = "Upload a file", description = "Upload an image file for use in features or other content")
    public ResponseEntity<ApiResponse> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            String filePath = fileStorageService.storeFile(file);
            
            Map<String, String> response = new HashMap<>();
            response.put("filePath", filePath);
            response.put("fileName", file.getOriginalFilename());
            response.put("fileSize", String.valueOf(file.getSize()));
            
            return ResponseEntity.ok(ApiResponse.builder()
                    .success(true)
                    .message("File uploaded successfully")
                    .data(response)
                    .build());
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("File upload failed: " + e.getMessage())
                    .build());
        }
    }

    @DeleteMapping("/{fileName}")
    @Operation(summary = "Delete a file", description = "Delete an uploaded file from Cloudinary")
    public ResponseEntity<ApiResponse> deleteFile(@PathVariable String fileName) {
        try {
            // For Cloudinary, we need the full URL or public ID
            // This endpoint might need to be updated to accept Cloudinary URLs instead of filenames
            log.warn("Delete by filename not supported for Cloudinary. Use full URL instead.");
            
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("Delete by filename not supported. Use Cloudinary URL instead.")
                    .build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.builder()
                    .success(false)
                    .message("File deletion failed: " + e.getMessage())
                    .build());
        }
    }

    @GetMapping("/check/{fileName}")
    @Operation(summary = "Check if file exists", description = "Check if a file exists in Cloudinary")
    public ResponseEntity<ApiResponse> checkFileExists(@PathVariable String fileName) {
        // For Cloudinary, we need the full URL to check existence
        // This endpoint might need to be updated to accept Cloudinary URLs instead of filenames
        log.warn("Check by filename not supported for Cloudinary. Use full URL instead.");
        
        Map<String, Boolean> response = new HashMap<>();
        response.put("exists", false);
        
        return ResponseEntity.ok(ApiResponse.builder()
                .success(true)
                .message("Check by filename not supported for Cloudinary. Use full URL instead.")
                .data(response)
                .build());
    }
} 