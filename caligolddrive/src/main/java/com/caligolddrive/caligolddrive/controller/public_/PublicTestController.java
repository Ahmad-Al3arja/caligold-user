package com.caligolddrive.caligolddrive.controller.public_;

import com.caligolddrive.caligolddrive.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public/test")
@Slf4j
@Tag(name = "Public Test", description = "Public test endpoints")
public class PublicTestController {
    
    @GetMapping("/ping")
    @Operation(summary = "Test ping endpoint")
    public ResponseEntity<ApiResponse> ping() {
        log.info("Ping endpoint accessed");
        return ResponseEntity.ok(ApiResponse.builder()
                .success(true)
                .message("Ping successful")
                .build());
    }
    
    @PostMapping("/echo")
    @Operation(summary = "Test echo endpoint")
    public ResponseEntity<ApiResponse> echo(@RequestBody Object data) {
        log.info("Echo endpoint accessed with data: {}", data);
        return ResponseEntity.ok(ApiResponse.builder()
                .success(true)
                .message("Echo successful")
                .data(data)
                .build());
    }
} 