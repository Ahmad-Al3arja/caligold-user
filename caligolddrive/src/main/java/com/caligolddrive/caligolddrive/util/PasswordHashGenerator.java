package com.caligolddrive.caligolddrive.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
        String password = "admin123";
        String hashedPassword = encoder.encode(password);
        
        System.out.println("Password: " + password);
        System.out.println("BCrypt Hash (strength 12): " + hashedPassword);
        
        // Verify the hash works
        boolean matches = encoder.matches(password, hashedPassword);
        System.out.println("Hash verification: " + matches);
        
        // Also verify against the hash from migration
        String migrationHash = "$2a$12$LQv3c1yqBw/Ac1GJJkgY8.Sp6vr0GQ2H/K7h/sPd2Y6VGEqOYCKQy";
        boolean migrationMatches = encoder.matches(password, migrationHash);
        System.out.println("Migration hash verification: " + migrationMatches);
        
        // Generate SQL update statement
        System.out.println("\n--- SQL Update Statement ---");
        System.out.println("UPDATE users SET password='" + hashedPassword + "' WHERE email='admin@caligolddrive.com';");
    }
} 