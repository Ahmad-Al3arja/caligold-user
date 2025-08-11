package com.caligolddrive.caligolddrive.controller;

import com.caligolddrive.caligolddrive.dto.request.LoginRequest;
import com.caligolddrive.caligolddrive.dto.response.AuthResponse;
import com.caligolddrive.caligolddrive.entity.User;
import com.caligolddrive.caligolddrive.entity.Role;
import com.caligolddrive.caligolddrive.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth") // Changed from "/api/auth" since context-path adds /api
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "Admin authentication operations")
public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping("/admin/login")
    @Operation(summary = "Admin login", description = "Authenticate admin user and receive JWT token")
    public ResponseEntity<AuthResponse> adminLogin(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            log.info("Admin login attempt for email: {}", loginRequest.getEmail());
            
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
            User user = (User) authentication.getPrincipal();
            
            // Check if user has ADMIN role
            boolean isAdmin = user.getRoles().stream()
                    .anyMatch(role -> role.getName() == Role.RoleName.ROLE_ADMIN);
            
            if (!isAdmin) {
                log.warn("Non-admin user attempted to login: {}", user.getEmail());
                return ResponseEntity.status(403).build(); // Forbidden
            }
            
            String token = jwtUtil.generateToken(user.getEmail());
            
            log.info("Admin user logged in successfully: {}", user.getEmail());
            
            return ResponseEntity.ok(new AuthResponse(
                    token, 
                    user.getEmail(), 
                    user.getFirstName(), 
                    user.getLastName()
            ));
            
        } catch (Exception e) {
            log.error("Admin login failed for email: {}", loginRequest.getEmail(), e);
            return ResponseEntity.status(401).build(); // Unauthorized
        }
    }
    
    @GetMapping("/admin/validate")
    @Operation(summary = "Validate admin token", description = "Validate if the provided token is valid and belongs to an admin")
    public ResponseEntity<AuthResponse> validateAdminToken() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.isAuthenticated()) {
                User user = (User) authentication.getPrincipal();
                
                // Double-check admin role
                boolean isAdmin = user.getRoles().stream()
                        .anyMatch(role -> role.getName() == Role.RoleName.ROLE_ADMIN);
                
                if (!isAdmin) {
                    return ResponseEntity.status(403).build();
                }
                
                return ResponseEntity.ok(new AuthResponse(
                        null, // Don't return token in validation response
                        user.getEmail(),
                        user.getFirstName(),
                        user.getLastName()
                ));
            }
            return ResponseEntity.status(401).build();
        } catch (Exception e) {
            log.error("Token validation failed", e);
            return ResponseEntity.status(401).build();
        }
    }
}