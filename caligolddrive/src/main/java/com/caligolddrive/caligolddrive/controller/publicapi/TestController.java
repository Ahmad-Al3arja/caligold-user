package com.caligolddrive.caligolddrive.controller.publicapi;

import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/public")
@Slf4j
public class TestController {
    
    @GetMapping("/test")
    public Map<String, Object> test() {
        log.info("Test endpoint called");
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Backend is working!");
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
    
    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "healthy");
        response.put("service", "CALI GOLD DRIVE API");
        response.put("version", "1.0.0");
        return response;
    }
} 