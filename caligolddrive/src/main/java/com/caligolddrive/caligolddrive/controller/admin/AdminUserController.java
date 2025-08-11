package com.caligolddrive.caligolddrive.controller.admin;

import com.caligolddrive.caligolddrive.dto.request.CreateUserRequest;
import com.caligolddrive.caligolddrive.dto.request.UpdateUserRequest;
import com.caligolddrive.caligolddrive.entity.User;
import com.caligolddrive.caligolddrive.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Admin User Management", description = "Admin user management operations")
@SecurityRequirement(name = "Bearer Authentication")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {
    
    private final UserService userService;
    
    @GetMapping
    @Operation(summary = "Get all users (admin)")
    public ResponseEntity<Page<User>> getAllUsers(Pageable pageable) {
        try {
            log.info("Admin fetching all users");
            Page<User> users = userService.getAllUsers(pageable);
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            log.error("Error fetching users for admin", e);
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID (admin)")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        try {
            log.info("Admin fetching user with ID: {}", id);
            return userService.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            log.error("Error fetching user with ID: {}", id, e);
            throw e;
        }
    }
    
    @PostMapping
    @Operation(summary = "Create new user")
    public ResponseEntity<User> createUser(@Valid @RequestBody CreateUserRequest request) {
        try {
            log.info("Admin creating new user: {}", request.getEmail());
            User createdUser = userService.createUser(request);
            return ResponseEntity.ok(createdUser);
        } catch (Exception e) {
            log.error("Error creating user", e);
            throw e;
        }
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update user")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest request) {
        try {
            log.info("Admin updating user with ID: {}", id);
            User updatedUser = userService.updateUser(id, request);
            return ResponseEntity.ok(updatedUser);
        } catch (Exception e) {
            log.error("Error updating user with ID: {}", id, e);
            throw e;
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            log.info("Admin deleting user with ID: {}", id);
            userService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Error deleting user with ID: {}", id, e);
            throw e;
        }
    }
} 